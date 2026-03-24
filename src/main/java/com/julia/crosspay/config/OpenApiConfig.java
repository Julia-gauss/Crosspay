package com.julia.crosspay.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI crosspayOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("CrossPay API")
                        .description("API REST para simulação de transferências internacionais com conversão de moedas e cálculo transparente de taxas.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Júlia Gauss Corrêa")
                                .email("seuemail@example.com"))
                        .license(new License()
                                .name("Uso acadêmico e portfólio")))
                .externalDocs(new ExternalDocumentation()
                        .description("Projeto CrossPay")
                        .url("https://github.com/seu-usuario/crosspay"));
    }
}