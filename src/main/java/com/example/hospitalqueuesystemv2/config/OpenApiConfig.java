package com.example.hospitalqueuesystemv2.config;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "Hospital Queue Management API",
                version = "${api.version}",
                description = "Shifoxonalar uchun navbat boshqaruv tizimi API hujjatlari",
                contact = @Contact(
                        name = "Navruzbek Gulomov",
                        email = "navruzbek.dev@gmail.com",
                        url = "https://github.com/developernavruzbek"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Spring 6 Wiki Documentation", url = "https://springshop.wiki.github.org/docs"
        ),
        servers = {
                @Server(
                        url = "http://localhost:8080",
                        description = "Local-Server"
                ),
                @Server(
                        url = "http://192.168.1.216:8080",
                        description = "LAN-Server"
                ),
                @Server(
                        url = "http://10.10.3.42:8080",
                        description = "Production-Server"
                )
        },
        security = {
                @SecurityRequirement(
                        name = "bearerAuth"
                )
        }
)

@SecurityScheme(
        name = "bearerAuth",
        description = "JWT auth description",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {

}

