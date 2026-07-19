package ru.roman.petclinic.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.roman.petclinic.client.PetClinicClient;
import ru.roman.petclinic.dto.ErrorResponse;
import ru.roman.petclinic.dto.Owner;
import ru.roman.petclinic.dto.SchemaValidationError;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class OwnerTest extends BaseTest {

    private int ownerId;

    Owner ownerRequest = new Owner(
            null,
            "Roman",
            "Shakhnovskii",
            "Test street 1",
            "Moscow",
            "1234567890",
            List.of()
    );

    Owner updatedOwnerRequest = new Owner(
            ownerId,
            "Evgeny",
            "Updated",
            "New street 2",
            "Saint Petersburg",
            "9999999999",
            List.of()
    );

    @Autowired
    private PetClinicClient petClinicClient;

    @Order(1)
    @Test
    @DisplayName("Создание владельца")
    void checkCreateOwner() {
        Owner ownerResponse = petClinicClient.createOwner(ownerRequest, 201, Owner.class);

        assertOwner(ownerResponse, ownerRequest);

        ownerId = ownerResponse.id();
    }

    @Order(2)
    @Test
    @DisplayName("Проверка получения созданного владельца по id")
    void checkReturnCreatedOwnerById() {
        Owner ownerResponse = petClinicClient.getOwnerById(ownerId, 200, Owner.class);

        assertOwner(ownerResponse, ownerRequest);
    }

    @Order(3)
    @Test
    @DisplayName("Проверка обновления созданного владельца по id")
    void checkUpdateCreatedOwnerById() {
        Owner ownerResponse = petClinicClient.updateOwner(ownerId, updatedOwnerRequest,200, Owner.class);

        assertOwner(ownerResponse, updatedOwnerRequest);

        // По контракту ожидаем 200 + ответ, фактически имеем 204 код без ответа
        // Логика работает правильно, но контракт стоит поправить, потом будут поправлены тесты
    }

    @Order(4)
    @Test
    @DisplayName("Проверка получения обновленного владельца в списке владельцев")
    void checkReturnUpdatedOwner() {
        Owner ownerResponse = Arrays.stream(petClinicClient.getOwners(200, Owner[].class))
                .filter(owner -> ownerId == owner.id())
                .findFirst()
                .orElseThrow(() -> new AssertionError("Owner с id=" + ownerId + " не найден в списке"));

        assertOwner(ownerResponse, updatedOwnerRequest);
    }

    @Order(5)
    @Test
    @DisplayName("Проверка удаления владельца")
    void checkDeleteOwner() {
        Owner ownerResponse = petClinicClient.deleteOwner(ownerId, 200, Owner.class);

        assertOwner(ownerResponse, updatedOwnerRequest);

        // Также контракт криво описан, ожидаем 200 + ответ, фактически имеем 204 код без ответа
        // Логика работает правильно, но контракт стоит поправить, потом будут поправлены тесты
    }

    @Order(6)
    @Test
    @DisplayName("Проверка получения удаленного владельца по id")
    void checkDeletedOwner() {
        ErrorResponse errorResponse = petClinicClient.getOwnerById(ownerId, 404, ErrorResponse.class);

        assertAll(
                () -> assertThat(errorResponse.type())
                        .as("type ошибки")
                        .isEqualTo(String.format("http://localhost:9966/petclinic/api/owner/%d", ownerId)),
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

        // По контракту есть тело ответа
    }

    private void assertOwner(Owner ownerResponse, Owner ownerRequest) {
        assertAll(
                () -> assertThat(ownerResponse.id())
                        .as("Owner id должен быть заполнен")
                        .isNotNull(),
                () -> assertThat(ownerResponse.firstName())
                        .as("Имя созданного owner")
                        .isEqualTo(ownerRequest.firstName()),
                () -> assertThat(ownerResponse.lastName())
                        .as("Фамилия созданного owner")
                        .isEqualTo(ownerRequest.lastName()),
                () -> assertThat(ownerResponse.address())
                        .as("Адрес созданного owner")
                        .isEqualTo(ownerRequest.address()),
                () -> assertThat(ownerResponse.city())
                        .as("Город созданного owner")
                        .isEqualTo(ownerRequest.city()),
                () -> assertThat(ownerResponse.telephone())
                        .as("Телефон созданного owner")
                        .isEqualTo(ownerRequest.telephone()),
                () -> assertThat(ownerResponse.pets())
                        .as("Список животных созданного owner")
                        .isEmpty()
        );
    }
}