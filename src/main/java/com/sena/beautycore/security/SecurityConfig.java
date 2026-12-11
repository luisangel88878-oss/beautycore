package com.sena.beautycore.security;

import java.util.List;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    // Servicio encargado de consultar usuarios y roles
    private final DetallesUsuarioService detallesUsuarioService;

    // Componente encargado de verificar las contraseñas
    private final PasswordEncoder passwordEncoder;

    // Filtro encargado de procesar los JWT
    private final JwtFilter jwtFilter;

    // Manejador de errores de autenticación - HTTP 401
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    // Manejador de errores de autorización - HTTP 403
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;

    // ==================================================
    // 1. CONFIGURACIÓN DE LA CADENA DE SEGURIDAD
    // ==================================================

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http

                // Configuración de CORS
                .cors(cors -> cors
                        .configurationSource(corsConfigurationSource()))

                // Desactivar CSRF para autenticación Bearer
                .csrf(csrf -> csrf.disable())

                // Desactivar formulario de inicio de sesión
                .formLogin(form -> form.disable())

                // Desactivar autenticación HTTP Basic
                .httpBasic(basic -> basic.disable())

                // Desactivar cierre de sesión basado en sesión HTTP
                .logout(logout -> logout.disable())

                // Desactivar almacenamiento de solicitudes en sesión
                .requestCache(cache -> cache.disable())

                // No utilizar sesiones HTTP para la autenticación
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // Configurar los manejadores de excepciones
                .exceptionHandling(excepciones -> excepciones
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(jwtAccessDeniedHandler))

                // Registrar el proveedor de autenticación
                .authenticationProvider(authenticationProvider())

                // ==========================================
                // REGLAS DE AUTORIZACIÓN
                // ==========================================

                .authorizeHttpRequests(auth -> auth

                        // Permitir el procesamiento interno de errores
                        .dispatcherTypeMatchers(DispatcherType.ERROR)
                        .permitAll()

                        // ----------------------------------
                        // DOCUMENTACIÓN SWAGGER
                        // ----------------------------------

                        .requestMatchers(
                                "/swagger-ui.html",
                                "/swagger-ui/**",
                                "/v3/api-docs",
                                "/v3/api-docs/**",
                                "/v3/api-docs.yaml")
                        .permitAll()

                        // ----------------------------------
                        // RUTAS PÚBLICAS
                        // ----------------------------------

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/auth/login",
                                "/api/usuarios-auth/registro",
                                "/api/usuarios-auth/registro-cliente")
                        .permitAll()

                        // ----------------------------------
                        // CATÁLOGOS PÚBLICOS
                        // ----------------------------------

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/productos",
                                "/api/productos/**",
                                "/api/categorias",
                                "/api/categorias/**")
                        .permitAll()

                        // ----------------------------------
                        // GESTIÓN DE USUARIOS
                        // ----------------------------------

                        .requestMatchers(
                                "/api/usuarios",
                                "/api/usuarios/**")
                        .hasAuthority("ROLE_ADMINISTRADOR")

                        // ----------------------------------
                        // GESTIÓN DE PEDIDOS
                        // ----------------------------------

                        .requestMatchers(
                                "/api/pedidos",
                                "/api/pedidos/**")
                        .hasAnyAuthority(
                                "ROLE_ADMINISTRADOR",
                                "ROLE_CLIENTE",
                                "ROLE_DOMICILIARIO")

                        // ----------------------------------
                        // GESTIÓN DE BODEGA E INGRESOS
                        // ----------------------------------

                        .requestMatchers(
                                "/api/bodega",
                                "/api/bodega/**",
                                "/api/ingresos",
                                "/api/ingresos/**")
                        .hasAnyAuthority(
                                "ROLE_ADMINISTRADOR",
                                "ROLE_BODEGA")

                        // ----------------------------------
                        // DEMÁS SOLICITUDES
                        // ----------------------------------

                        .anyRequest()
                        .authenticated())

                // Registrar nuestro filtro JWT
                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // ==================================================
    // 2. PROVEEDOR DE AUTENTICACIÓN
    // ==================================================

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        // Establecer el servicio encargado de consultar usuarios
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(
                detallesUsuarioService);

        // Establecer el mecanismo de verificación de contraseñas
        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    // ==================================================
    // 3. ADMINISTRADOR DE AUTENTICACIÓN
    // ==================================================

    @Bean
    public AuthenticationManager authenticationManager() {

        return new ProviderManager(
                authenticationProvider());
    }

    // ==================================================
    // 4. CONFIGURACIÓN DE CORS
    // ==================================================

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        // Orígenes autorizados para consumir nuestra API
        configuration.setAllowedOrigins(List.of(
        "http://localhost:5173",
        "http://localhost:3000",
        "http://localhost:5500",
        "http://127.0.0.1:5500",
        "http://localhost:5501",
        "http://127.0.0.1:5501",
        "http://localhost:8081",
        "http://127.0.0.1:8081"));
        // Métodos HTTP permitidos
        configuration.setAllowedMethods(List.of(
                "GET",
                "POST",
                "PUT",
                "PATCH",
                "DELETE",
                "OPTIONS"));

        // Encabezados permitidos en las solicitudes
        configuration.setAllowedHeaders(List.of(
                "Authorization",
                "Content-Type",
                "Accept"));

        // Encabezados disponibles para el frontend
        configuration.setExposedHeaders(List.of(
                "WWW-Authenticate"));

        // No utilizaremos cookies para la autenticación
        configuration.setAllowCredentials(false);

        // Tiempo de almacenamiento de la respuesta preflight
        configuration.setMaxAge(3600L);

        // Aplicar la configuración a todas las rutas
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration(
                "/**",
                configuration);

        return source;
    }

    // ==================================================
    // 5. EVITAR EL REGISTRO DUPLICADO DEL FILTRO JWT
    // ==================================================

    @Bean
    public FilterRegistrationBean<JwtFilter> jwtFilterRegistration() {

        FilterRegistrationBean<JwtFilter> registration =
                new FilterRegistrationBean<>(jwtFilter);

        // Evitar que el contenedor Servlet registre
        // automáticamente nuestro filtro
        registration.setEnabled(false);

        return registration;
    }
}