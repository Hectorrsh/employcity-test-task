package ru.roman.petclinic.config;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.qameta.allure.restassured.AllureRestAssured;

@Configuration
public class ApiClientConfig {

    @Bean
    public RequestSpecification requestSpecification(ApiProperties apiProperties) {
        return new RequestSpecBuilder()
                .setBaseUri(apiProperties.baseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .addFilter(new AllureRestAssured())
                .build();
    }
}