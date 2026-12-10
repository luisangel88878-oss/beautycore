package com.sena.beautycore.security;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

/**
 * Servicio encargado de todo el ciclo de vida del token JWT:
 * - Generar y firmar un token nuevo cuando el usuario se autentica.
 * - Leer los datos (claims) que vienen dentro del token.
 * - Comprobar que el token no haya sido manipulado, que pertenezca al usuario y que no esté vencido.
 */
@Service // Marca esta clase como un servicio de Spring para poder inyectarla en filtros o controladores de auth
public class JwtService {

    // Llave secreta criptográfica (HMAC) usada para firmar tokens y verificar que nadie los alteró
    private final SecretKey clave;

    // Cuánto tiempo dura un token antes de vencer, expresado en milisegundos (ej. 3600000 = 1 hora)
    private final long tiempoExpiracion;

    // Analizador de JJWT configurado con la llave secreta para verificar firmas y leer el contenido
    private final JwtParser jwtParser;

    // ==================================================
    // CONSTRUCTOR E INICIALIZACIÓN
    // ==================================================

    /**
     * Spring inyecta automáticamente los valores desde application.properties o application.yml
     * usando la anotación @Value.
     */
    public JwtService(
            @Value("${security.jwt.secret}") String claveSecreta,
            @Value("${security.jwt.expiration}") long tiempoExpiracion) {

        // Convertimos la clave secreta en texto Base64 a un objeto SecretKey listo para firmar/verificar
        this.clave = obtenerClave(claveSecreta);

        // Evitamos arrancar la aplicación con un tiempo de expiración cero o negativo
        if (tiempoExpiracion <= 0) {
            throw new IllegalArgumentException(
                    "El tiempo de expiración debe ser mayor que cero");
        }

        this.tiempoExpiracion = tiempoExpiracion;

        // Preparamos el parser una sola vez: cada vez que llegue un token, verificará su firma con 'this.clave'
        this.jwtParser = Jwts.parser()
                .verifyWith(this.clave)
                .build();
    }

    // ==================================================
    // 1. OBTENER LA CLAVE CRIPTOGRÁFICA
    // ==================================================

    private SecretKey obtenerClave(String claveSecreta) {

        // Decodificamos la cadena Base64 para obtener el arreglo de bytes original
        byte[] claveBytes = Decoders.BASE64.decode(claveSecreta);

        // Creamos una llave segura compatible con algoritmos HMAC-SHA (como HS256)
        return Keys.hmacShaKeyFor(claveBytes);
    }

    // ==================================================
    // 2. GENERAR TOKEN JWT
    // ==================================================

    /**
     * Crea un JWT firmado para el usuario indicado (por ejemplo, su correo o username).
     */
    public String generarToken(String usuario) {

        // Nos aseguramos de no generar tokens vacíos o sin dueño
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException(
                    "El usuario es obligatorio para generar el token");
        }

        // Momento exacto en que se crea el token
        Date fechaEmision = new Date();

        // Sumamos los milisegundos de vigencia a la hora actual para obtener cuándo caduca
        Date fechaExpiracion = new Date(
                fechaEmision.getTime() + tiempoExpiracion);

        // Armamos el JWT:
        // - subject: quién es el dueño del token
        // - issuedAt: cuándo se emitió
        // - expiration: cuándo vence
        // - signWith: firma criptográfica con algoritmo HS256 y nuestra clave secreta
        // - compact(): lo convierte en la cadena de texto final (header.payload.signature)
        return Jwts.builder()
                .subject(usuario)
                .issuedAt(fechaEmision)
                .expiration(fechaExpiracion)
                .signWith(clave, Jwts.SIG.HS256)
                .compact();
    }

    // ==================================================
    // 3. OBTENER LOS CLAIMS DEL TOKEN
    // ==================================================

    /**
     * Los "claims" son los datos o propiedades guardados dentro del payload del JWT
     * (como subject, fecha de emisión, fecha de expiración, etc.).
     * Si el token está alterado o expirado, parseSignedClaims lanzará una excepción.
     */
    private Claims obtenerClaims(String token) {

        return jwtParser
                .parseSignedClaims(token)
                .getPayload();
    }

    // ==================================================
    // 4. EXTRAER EL NOMBRE DE USUARIO
    // ==================================================

    // Obtiene el "subject" del token, que aquí guardamos como el identificador del usuario
    public String extraerUsuario(String token) {

        return obtenerClaims(token).getSubject();
    }

    // ==================================================
    // 5. EXTRAER LA FECHA DE EMISIÓN
    // ==================================================

    // Obtiene la fecha en que fue creado el token (iat)
    public Date extraerEmision(String token) {

        return obtenerClaims(token).getIssuedAt();
    }

    // ==================================================
    // 6. EXTRAER LA FECHA DE EXPIRACIÓN
    // ==================================================

    // Obtiene la fecha límite de validez del token (exp)
    public Date extraerExpiracion(String token) {

        return obtenerClaims(token).getExpiration();
    }

    // ==================================================
    // 7. COMPROBAR LA EXPIRACIÓN DEL TOKEN
    // ==================================================

    private boolean tokenExpirado(Claims claims) {

        Date expiracion = claims.getExpiration();

        // Si no tiene fecha de expiración o si la fecha de vencimiento ya pasó respecto a "ahora",
        // consideramos el token expirado (no válido)
        return expiracion == null
                || !expiracion.after(new Date());
    }

    // ==================================================
    // 8. VALIDAR TOKEN JWT
    // ==================================================

    /**
     * Verifica que el token sea auténtico, corresponda al usuario cargado desde la BD
     * y siga vigente.
     */
    public boolean validarToken(
            String token,
            UserDetails userDetails) {

        try {

            // Si la firma no coincide o el formato es malo, aquí salta al catch y retorna false
            Claims claims = obtenerClaims(token);

            // Extraemos el usuario que dice el token
            String usuario = claims.getSubject();

            // Solo es válido si:
            // 1) el token trae usuario,
            // 2) coincide exactamente con el username del UserDetails, y
            // 3) el token aún no ha expirado
            return usuario != null
                    && usuario.equals(userDetails.getUsername())
                    && !tokenExpirado(claims);

        } catch (JwtException | IllegalArgumentException ex) {

            // Cualquier problema al leer o verificar el JWT significa que no debemos confiar en él
            return false;
        }
    }
}