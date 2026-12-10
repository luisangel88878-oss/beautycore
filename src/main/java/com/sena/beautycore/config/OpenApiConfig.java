package com.sena.beautycore.config;

import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;


@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API REST - Sistema de Gestión Sky Heart",
        description = "API REST para la gestión de usuarios, productos, "
                + "pedidos, inventario, domicilios y devoluciones "
                + "del sistema Sky Heart.",
        version = "1.0.0",
        contact = @Contact(
            name = " Desarrollo ADSO - BEAUTYCORE"
        )
    )
)
public class OpenApiConfig {

}
