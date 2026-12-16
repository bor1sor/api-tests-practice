package ru.sber.qa;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class FirstApiTest {

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    @DisplayName("Проверка получения данных пользователя по ID")
    void shouldGetUserById() {
        given()
            .log().all()
        .when()
            .get("/users/1")
        .then()
            .log().body()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("username", equalTo("Bret"))
            .body("email", notNullValue())
            .body("address.city", notNullValue());
    }

    @Test
    @DisplayName("Проверка 404 для несуществующего пользователя")
    void shouldReturn404ForNonExistentUser() {
        given()
            .log().all()
        .when()
            .get("/users/999")
        .then()
            .log().body()
            .statusCode(404);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, 999999})
    @DisplayName("Проверка 404 для невалидных ID")
    void shouldReturn404ForInvalidIds(int userId) {
        given()
            .log().all()
        .when()
            .get("/users/" + userId)
        .then()
            .statusCode(404);
    }

    @Test
    @DisplayName("Создание нового пользователя")
    void shouldCreateUser() {
        String requestBody = """
                {
                  "name": "Test User",
                  "username": "testuser",
                  "email": "test@example.com"
                }
                """;

        given()
            .contentType("application/json")
            .body(requestBody)
            .log().all()
        .when()
            .post("/users")
        .then()
            .log().body()
            .statusCode(201)
            .body("name", equalTo("Test User"))
            .body("username", equalTo("testuser"));
    }
}