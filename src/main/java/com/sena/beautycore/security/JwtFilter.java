package com.sena.beautycore.security;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.AccountStatusUserDetailsChecker;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

/**
 * Filtro de seguridad que intercepta las peticiones HTTP antes de que lleguen a los controladores.
 *
 * Extiende OncePerRequestFilter para garantizar que este filtro se ejecute UNA SOLA VEZ
 * por cada petición HTTP (evitando que se repita si hay redirecciones o despachos internos).
 */
@Component // Registra el filtro como un bean de Spring para poder usarlo en SecurityConfig
@RequiredArgsConstructor // Genera el constructor con los campos 'final' inyectados
public class JwtFilter extends OncePerRequestFilter {

    // Servicio propio para leer datos del token JWT y comprobar que sea válido
    private final JwtService jwtService;

    // Servicio propio que busca al usuario en la base de datos y carga sus roles/permisos
    private final DetallesUsuarioService detallesUsuarioService;

    // Manejador que devuelve un error 401 en JSON cuando el token falta, es inválido o está vencido
    private final JwtAuthenticationEntryPoint authenticationEntryPoint;

    // Utilidad de Spring Security que revisa si la cuenta está habilitada, bloqueada, activa o expirada
    private final AccountStatusUserDetailsChecker verificadorCuenta = new AccountStatusUserDetailsChecker();

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, // Petición que llega del cliente (headers, URL, IP, etc.)
            HttpServletResponse response, // Respuesta que se enviará de vuelta al cliente
            FilterChain filterChain) // Cadena de filtros: sirve para pasar la petición al siguiente filtro/controlador
            throws ServletException, IOException {

        // ==================================================
        // 1. RECUPERAR EL ENCABEZADO AUTHORIZATION
        // ==================================================
        // Buscamos la cabecera "Authorization", donde normalmente viene algo como: "Bearer eyJhbGciOi..."
        String encabezado = request.getHeader(HttpHeaders.AUTHORIZATION);

        // Si no viene la cabecera o no empieza con "Bearer " (ignorando mayúsculas/minúsculas),
        // no intentamos leer ningún token: simplemente dejamos pasar la petición.
        // (Si la ruta es pública como /login o /registro, pasará sin problema; si es privada,
        // Spring Security se encargará de rechazarla más adelante).
        if (encabezado == null || !encabezado.regionMatches(true, 0, "Bearer ", 0, 7)) {
            filterChain.doFilter(request, response);
            return;
        }

        // ==================================================
        // 2. EXTRAER EL TOKEN JWT
        // ==================================================
        // "Bearer " tiene exactamente 7 caracteres (6 letras + 1 espacio), así que cortamos desde ahí
        String token = encabezado.substring(7);

        try {
            // ==============================================
            // 3. EXTRAER EL USUARIO DEL TOKEN
            // ==============================================
            // Leemos el subject/usuario guardado dentro del JWT
            String usuario = jwtService.extraerUsuario(token);

            // Si el token no trae un usuario o viene vacío, lanzamos una excepción de credenciales inválidas
            if (usuario == null || usuario.isBlank()) {
                throw new BadCredentialsException("El token no contiene un usuario válido");
            }

            // ==============================================
            // 4. VERIFICAR EL CONTEXTO DE SEGURIDAD
            // ==============================================
            // Solo autenticamos si todavía no hay un usuario autenticado en el contexto actual
            if (SecurityContextHolder.getContext().getAuthentication() == null) {

                // ==========================================
                // 5. CONSULTAR USUARIO Y ROLES ACTIVOS
                // ==========================================
                // Buscamos el usuario en BD usando tu implementación de UserDetailsService
                UserDetails userDetails = detallesUsuarioService.loadUserByUsername(usuario);

                // ==========================================
                // 6. VALIDAR EL TOKEN
                // ==========================================
                // Comprobamos que la firma sea correcta, que no haya expirado y que pertenezca a este usuario
                if (!jwtService.validarToken(token, userDetails)) {
                    throw new BadCredentialsException("El token JWT no es válido");
                }

                // ==========================================
                // 7. VERIFICAR EL ESTADO DE LA CUENTA
                // ==========================================
                // Valida flags de UserDetails (por ejemplo, si el usuario está deshabilitado o bloqueado)
                verificadorCuenta.check(userDetails);

                // ==========================================
                // 8. CREAR EL OBJETO DE AUTENTICACIÓN
                // ==========================================
                // Creamos el token de autenticación de Spring Security con el usuario y sus roles/autoridades.
                // El segundo parámetro (credentials) va en null porque ya validamos con JWT y no usamos contraseña aquí.
                UsernamePasswordAuthenticationToken autenticacion =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities());

                // Agregamos detalles extra de la petición HTTP (como dirección IP o sesión)
                autenticacion.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // ==========================================
                // 9. ESTABLECER EL CONTEXTO DE SEGURIDAD
                // ==========================================
                // Guardamos la autenticación en el SecurityContextHolder para que el resto de la app
                // (filtros posteriores, @PreAuthorize, controladores) sepa quién está haciendo la petición
                SecurityContext contexto = SecurityContextHolder.createEmptyContext();
                contexto.setAuthentication(autenticacion);
                SecurityContextHolder.setContext(contexto);
            }

        } catch (JwtException | IllegalArgumentException ex) {
            // Si el token está mal formado, alterado, expirado o firmado con otra clave:
            // limpiamos cualquier autenticación previa y respondemos con 401 en formato JSON
            SecurityContextHolder.clearContext();
            authenticationEntryPoint.commence(
                    request,
                    response,
                    new BadCredentialsException("Token JWT inválido o expirado", ex));
            return;

        } catch (AuthenticationException ex) {
            // Si el usuario no existe, la cuenta está bloqueada/deshabilitada o falla la autenticación:
            // limpiamos el contexto y devolvemos 401 usando el mismo EntryPoint
            SecurityContextHolder.clearContext();
            authenticationEntryPoint.commence(request, response, ex);
            return;
        }

        // ==================================================
        // 10. CONTINUAR LA CADENA DE FILTROS
        // ==================================================
        // Todo salió bien: dejamos que la petición siga hacia los siguientes filtros o hacia el controlador
        filterChain.doFilter(request, response);
    }
}