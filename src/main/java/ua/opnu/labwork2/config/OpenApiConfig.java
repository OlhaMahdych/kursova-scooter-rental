package ua.opnu.labwork2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Система управління орендою електросамокатів")
                        .version("1.0.0")
                        .description("""
                                Бекенд-сервіс для управління системою оренди електросамокатів у місті.
                                
                                Система забезпечує:
                                - Реєстрацію та управління користувачами
                                - Облік електросамокатів та їх технічних категорій
                                - Управління поїздками (початок, завершення, історія)
                                - Управління станціями паркування
                                - Аналітику та пошук
                                
                                Технології: Java 17, Spring Boot, Spring Data JPA, PostgreSQL, Lombok.
                                """)
                        .contact(new Contact()
                                .name("Кафедра програмної інженерії, ОПНУ")
                                .email("student@opnu.edu.ua")
                        )
                );
    }
}