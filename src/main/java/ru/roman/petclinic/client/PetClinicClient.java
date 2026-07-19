package ru.roman.petclinic.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.springframework.stereotype.Component;
import ru.roman.petclinic.dto.Owner;

import static io.restassured.RestAssured.given;

@Component
public class PetClinicClient {

    private final static String ACTUATOR_HEALTH = "/actuator/health";
    private final static String OWNERS = "/api/owners";
    private final static String OWNERS_ID = OWNERS + "/{id}";


    private final RequestSpecification requestSpecification;

    public PetClinicClient(RequestSpecification requestSpecification) {
        this.requestSpecification = requestSpecification;
    }

    @Step("Проверить состояние приложения")
    public <T> T getHealth(int expectedStatusCode, Class<T> responseType) {
        Response response = given()
                .spec(requestSpecification)
                .when()
                .get(ACTUATOR_HEALTH);

        return parseResponse(response, expectedStatusCode, responseType);
    }

    @Step("Создать владельца")
    public <T> T createOwner(Owner owner, int expectedStatusCode, Class<T> responseType) {
        Response response = given()
                .spec(requestSpecification)
                .body(owner)
                .when()
                .post(OWNERS);

        return parseResponse(response, expectedStatusCode, responseType);
    }

    @Step("Получить список владельцев")
    public <T> T getOwners(int expectedStatusCode, Class<T> responseType) {
        Response response = given()
                .spec(requestSpecification)
                .when()
                .get(OWNERS);

        return parseResponse(response, expectedStatusCode, responseType);
    }

    @Step("Получить владельца с id={id}")
    public <T> T getOwnerById(Integer id, int expectedStatusCode, Class<T> responseType) {
        Response response = given()
                .spec(requestSpecification)
                .pathParam("id", id)
                .when()
                .get(OWNERS_ID);

        return parseResponse(response, expectedStatusCode, responseType);
    }

    @Step("Обновить владельца с id={id}")
    public <T> T updateOwner(Integer id, Owner owner, int expectedStatusCode, Class<T> responseType) {
        Response response = given()
                .spec(requestSpecification)
                .pathParam("id", id)
                .body(owner)
                .when()
                .put(OWNERS_ID);

        return parseResponse(response, expectedStatusCode, responseType);
    }

    @Step("Удалить владельца с id={id}")
    public <T> T deleteOwner(Integer id, int expectedStatusCode, Class<T> responseType) {
        Response response = given()
                .spec(requestSpecification)
                .pathParam("id", id)
                .when()
                .delete(OWNERS_ID);

        return parseResponse(response, expectedStatusCode, responseType);
    }

    private <T> T parseResponse(
            Response response,
            int expectedStatusCode,
            Class<T> responseType
    ) {
        Response validatedResponse = response.then()
                .statusCode(expectedStatusCode)
                .extract()
                .response();

        if (responseType == Void.class) {
            return null;
        }

        String responseBody = validatedResponse.getBody().asString();

        if (responseBody.isBlank()) {
            throw new AssertionError(
                    "Ожидалось тело ответа типа %s, но сервер вернул пустой body. HTTP status: %d"
                            .formatted(
                                    responseType.getSimpleName(),
                                    validatedResponse.statusCode()
                            )
            );
        }

        return validatedResponse.as(responseType);
    }
}
