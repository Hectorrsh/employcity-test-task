package ru.roman.petclinic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import ru.roman.petclinic.config.ApiProperties;

@SpringBootApplication
@EnableConfigurationProperties(ApiProperties.class)
public class PetclinicTestsApplication {

    public static void main(String[] args) {
        SpringApplication.run(PetclinicTestsApplication.class, args);
    }
}