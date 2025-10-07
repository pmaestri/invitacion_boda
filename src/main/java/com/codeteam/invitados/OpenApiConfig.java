package com.codeteam.invitados;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;

@OpenAPIDefinition(
    info = @Info(
        title = "API Invitados",
        version = "1.0.0",
        description = "API para gestionar invitados",
        contact = @Contact(name = "Equipo Backend", email = "dev@example.com")
    )
)
public class OpenApiConfig { }