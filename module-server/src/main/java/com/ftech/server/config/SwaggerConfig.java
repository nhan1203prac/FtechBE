package com.ftech.server.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        OpenAPI openAPI = new OpenAPI();

        Info info = new Info();
        info.setTitle("FTech API Documentation");
        info.setDescription("FTech Backend");
        info.setVersion("1.0.0");

        License license = new License();
        license.setName("Ftech 1.0");
        license.setUrl("http://springdoc.org");
        info.setLicense(license);

        Server localServer = new Server();
        localServer.setUrl("http://localhost:8080/api");
        localServer.setDescription("Môi trường Local");

        SecurityScheme securityScheme = new SecurityScheme();
        securityScheme.setName("Authorization");
        securityScheme.setType(SecurityScheme.Type.HTTP);
        securityScheme.setScheme("bearer");
        securityScheme.setBearerFormat("JWT");
        securityScheme.setIn(SecurityScheme.In.HEADER);

        Components components = new Components();
        components.addSecuritySchemes("Token", securityScheme);

        SecurityRequirement securityRequirement = new SecurityRequirement();
        securityRequirement.addList("Token");

        openAPI.setInfo(info);
        openAPI.setServers(List.of(localServer));
        openAPI.setComponents(components);
        openAPI.setSecurity(List.of(securityRequirement));

        return openAPI;
    }
}