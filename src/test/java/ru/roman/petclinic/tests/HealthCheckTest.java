package ru.roman.petclinic.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.roman.petclinic.client.PetClinicClient;
import ru.roman.petclinic.dto.ActuatorHealthResponse;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class HealthCheckTest extends BaseTest {

    @Autowired
    private PetClinicClient petClinicClient;

    @Test
    @DisplayName("Проверка статуса приложения")
    void checkHealthStatus() {
        ActuatorHealthResponse actuatorHealthResponse = petClinicClient.getHealth(200, ActuatorHealthResponse.class);

        assertThat(actuatorHealthResponse.status())
                .as("Статус приложения должен быть UP")
                .isEqualTo("UP");
    }
}