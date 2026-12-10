package com.sena.beautycore.security;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.sena.beautycore.exeptions.ApiErrorResponse;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

/**
 * Esta clase se ejecuta cuando alguien intenta acceder a una ruta protegida
 * SIN estar autenticado (por ejemplo, sin enviar token JWT, con un token inválido
 * o con un token ya expirado).
 * Spring Security llama automáticamente al método commence() de esta clase.
 */
@Component // Registra esta clase como un bean de Spring para poder inyectarla en SecurityConfig
@RequiredArgsConstructor // Genera el constructor con los campos 'final' (en este caso, objectMapper)
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    // ObjectMapper convierte nuestro objeto ApiErrorResponse en un JSON para la respuesta
    private final ObjectMapper objectMapper;

    @Override
    public void commence(
            HttpServletRequest request, // Datos de la petición entrante (ej. la URL solicitada)
            HttpServletResponse response, // Objeto que usamos para armar la respuesta HTTP
            AuthenticationException authException) // Motivo por el que falló la autenticación
            throws IOException, ServletException {

        // 401 UNAUTHORIZED significa: "No sé quién eres o tu autenticación no es válida"
        // (A diferencia del 403 FORBIDDEN, donde sí estás autenticado pero te faltan permisos)
        HttpStatus status = HttpStatus.UNAUTHORIZED;

        // Construimos el cuerpo del error usando el mismo DTO en toda la API
        ApiErrorResponse error = ApiErrorResponse.builder()
                .timestamp(LocalDateTime.now()) // Momento exacto en el que ocurrió el error
                .status(status.value()) // Código HTTP numérico: 401
                .error(status.getReasonPhrase()) // Texto estándar del estado: "Unauthorized"
                .message("Se requiere una autenticación válida") // Mensaje claro para el cliente
                .path(request.getRequestURI()) // Ruta exacta a la que se intentó entrar
                .build();

        // Asignamos el código de estado 401 a la respuesta HTTP
        response.setStatus(status.value());

        // Indicamos que el cuerpo de la respuesta va en formato JSON
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        // Aseguramos codificación UTF-8 para que las tildes y caracteres especiales se vean bien
        response.setCharacterEncoding("UTF-8");

        // Cabecera estándar HTTP que avisa que se espera autenticación de tipo Bearer (JWT)
        response.setHeader(HttpHeaders.WWW_AUTHENTICATE, "Bearer");

        // Escribimos el JSON generado directamente en el flujo de salida de la respuesta
        objectMapper.writeValue(response.getOutputStream(), error);
    }
}
