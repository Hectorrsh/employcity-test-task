package ru.roman.petclinic.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.roman.petclinic.client.PetClinicClient;
import ru.roman.petclinic.dto.ErrorResponse;
import ru.roman.petclinic.dto.Owner;
import ru.roman.petclinic.dto.SchemaValidationError;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

@SpringBootTest
class OwnerNegativeTest extends BaseTest {

    Owner ownerRequest = new Owner(
            null,
            null,
            "Shakhnovskii",
            "Test street 1",
            "Moscow",
            "1234567890",
            List.of()
    );

    @Autowired
    private PetClinicClient petClinicClient;

    @Test
    @DisplayName("Негативный кейс на создание владельца")
    void checkNegativeCreateOwner() {
        ErrorResponse errorResponse = petClinicClient.createOwner(ownerRequest, 400, ErrorResponse.class);

        assertAll(
                () -> assertThat(errorResponse.type())
                        .as("type ошибки")
                        .isEqualTo("http://localhost:9966/petclinic/api/owner"),
                () -> assertThat(errorResponse.title())
                        .as("title ошибки")
                        .isEqualTo("NoResourceFoundException"),
                () -> assertThat(errorResponse.status())
                        .as("status ошибки")
                        .isEqualTo(500),
                () -> assertThat(errorResponse.detail())
                        .as("detail ошибки")
                        .isEqualTo("No static resource api/owner."),
                () -> assertThat(errorResponse.timestamp())
                        .as("timestamp ошибки")
                        .isNotNull(),
                () -> assertThat(errorResponse.schemaValidationErrors())
                        .as("Ошибка валидации")
                        .extracting(SchemaValidationError::message)
                        .contains(
                                "[Path '/lastName'] Instance type (null) does not match any allowed primitive type (allowed: ['string'])"
                        )
        );

        // Фактический ответ API не соответствует описанному контракту
    }
}