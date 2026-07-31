package com.healthcare.triage.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "KeycloakJWT";

        return new OpenAPI()
                .info(new Info()
                        .title("AetherCare AI - Healthcare Triage & Booking API")
                        .version("1.0.0")
                        .description("REST API documentation for AI-driven clinical triage assessment, specialist auto-matching, doctor slot booking, and Telegram reminder integration.")
                        .contact(new Contact()
                                .name("AetherCare Clinical AI Team")
                                .email("support@aethercare-ai.org")
                                .url("https://aethercare-ai.org"))
                        .license(new License().name("MIT License").url("https://opensource.org/licenses/MIT")))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Enter Keycloak Bearer Token for authenticated endpoints")));
    }
}
