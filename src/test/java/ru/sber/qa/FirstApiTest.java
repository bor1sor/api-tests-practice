package ru.sber.qa;

import io.restassured.RestAssured;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class FirstApiTest {

    @Test
    @DisplayName("Проверка получения данных пользователя по ID")
    void shouldGetUserById() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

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
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()
            .log().all()
        .when()
            .get("/users/999")
        .then()
            .log().body()
            .statusCode(404);
    }
}