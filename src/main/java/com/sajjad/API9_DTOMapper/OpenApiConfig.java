package com.sajjad.API9_DTOMapper;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI().info(new Info().title("Users API")
                .description("CRUD + Validation + DTO/Mapper + Pagination/Sorting/Search")
                .version("1.0.0").contact(new Contact().name("Sajjad").email("test"))
                .license(new License().name("Apache 2.0").url("test")));
    }
}
