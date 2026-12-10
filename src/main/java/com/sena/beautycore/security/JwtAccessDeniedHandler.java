package com.sena.beautycore.security;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import com.sena.beautycore.exeptions.ApiErrorResponse;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

/**
 * Esta clase se ejecuta cuando un usuario SÍ está autenticado (tiene un token válido),
 * pero NO tiene permiso o rol suficiente para entrar a cierta ruta o acción (por ejemplo,
 * un rol USER intentando entrar a una ruta de ADMIN).
 * Spring Security llama automáticamente al método handle() de esta clase.
 */
@Component // Le dice a Spring que cree y administre esta clase como un bean para poder inyectarla
@RequiredArgsConstructor // Genera el constructor con los campos 'final' (en este caso, objectMapper)

public class JwtAccessDeniedHandler implements AccessDeniedHandler {

    // ObjectMapper sirve para transformar un objeto de Java (como ApiErrorResponse) en un texto JSON
    private final ObjectMapper objectMapper;

    @Override
    public void handle(
            HttpServletRequest request, // Contiene los datos de la petición que llegó (como la URL pedida)
            HttpServletResponse response, // Nos permite armar y enviar la respuesta HTTP al cliente
            AccessDeniedException accessDeniedException) // El detalle de por qué se denegó el acceso
            throws IOException, ServletException {

        // 403 FORBIDDEN significa: "Sé quién eres, pero no tienes permiso aquí"
        // (Distinto al 401 UNAUTHORIZED, que es cuando no has iniciado sesión o el token no es válido)
        HttpStatus status = HttpStatus.FORBIDDEN;

        // Armamos el cuerpo del error usando el patrón Builder de Lombok para mantener
        // el mismo formato de error en toda la API
        ApiErrorResponse error = ApiErrorResponse.builder()
                .timestamp(LocalDateTime.now()) // Fecha y hora exacta en que ocurrió el error
                .status(status.value()) // Código numérico HTTP: 403
                .error(status.getReasonPhrase()) // Texto estándar del estado: "Forbidden"
                .message("No tiene permisos para realizar esta operación") // Mensaje claro para quien consume la API
                .path(request.getRequestURI()) // La ruta exacta que intentó consultar (ej. /api/usuarios)
                .build();

        // Indicamos en la respuesta HTTP que el código de estado será 403
        response.setStatus(status.value());

        // Le avisamos al cliente (Postman, navegador, frontend) que le vamos a responder con un JSON
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        // Usamos UTF-8 para que las tildes y caracteres en español no salgan dañados
        response.setCharacterEncoding("UTF-8");

        // Escribimos el objeto 'error' convertido a JSON directamente dentro del cuerpo de la respuesta
        objectMapper.writeValue(response.getOutputStream(), error);
    }
}
