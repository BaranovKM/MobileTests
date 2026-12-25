package api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.SneakyThrows;

import static org.hamcrest.Matchers.isOneOf;

/**
 * Базовый класс для работы с API микросервисов.
 *
 * Обеспечивает:
 * - Базовые HTTP-методы (GET, POST, PUT, PATCH, DELETE)
 * - Валидацию статус-кодов для каждого метода
 * - Аттач запроса/ответа в Allure
 * - Парсинг JSON-ответов в произвольный тип через Jackson
 *
 */
public abstract class BaseApi {
    protected static final String BASE_URL = "https://some.bank.ru/api/v1";

    protected RequestSpecification spec;
    private final ObjectMapper objectMapper = new ObjectMapper();

    protected BaseApi() {
        spec = RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + TokenManager.getAccessToken());
    }

    // ======================== HTTP-методы ========================

    /**
     * Выполняет GET-запрос.
     */
    protected Response get(String path) {
        return spec.when()
                .get(path)
                .then()
                .statusCode(isOneOf(200))
                .log().ifError()
                .extract().response();
    }

    /**
     * Выполняет POST-запрос с телом.
     */
    protected Response post(String path, Object body) {
        return spec.body(body)
                .when()
                .post(path)
                .then()
                .statusCode(isOneOf(200, 201))
                .log().ifError()
                .extract().response();
    }

    /**
     * Выполняет POST-запрос без тела.
     */
    protected Response post(String path) {
        return spec.when()
                .post(path)
                .then()
                .statusCode(isOneOf(200, 201))
                .log().ifError()
                .extract().response();
    }

    /**
     * Выполняет PUT-запрос с телом.
     */
    protected Response put(String path, Object body) {
        return spec.body(body)
                .when()
                .put(path)
                .then()
                .statusCode(isOneOf(200, 204))
                .log().ifError()
                .extract().response();
    }

    /**
     * Выполняет PATCH-запрос с телом.
     */
    protected Response patch(String path, Object body) {
        return spec.body(body)
                .when()
                .patch(path)
                .then()
                .statusCode(isOneOf(200, 204))
                .log().ifError()
                .extract().response();
    }

    /**
     * Выполняет PATCH-запрос без тела
     */
    protected Response patch(String path) {
        return spec.when()
                .patch(path)
                .then()
                .statusCode(isOneOf(200, 204))
                .log().ifError()
                .extract().response();
    }

    /**
     * Выполняет DELETE-запрос.
     */
    protected Response delete(String path) {
        return spec.when()
                .delete(path)
                .then()
                .statusCode(isOneOf(200, 202, 204))
                .log().ifError()
                .extract().response();
    }

    // ======================== Парсинг ========================

    /**
     * Парсит Response в указанный тип.
     */
    @SneakyThrows
    protected <T> T parseResponse(Response response, Class<T> clazz) {
        //TODO add PII masking
        String body = response.getBody().asString();
        Allure.addAttachment("API Response", "application/json", body);
        return objectMapper.readValue(body, clazz);
    }

    /**
     * Парсит Response в указанный тип через TypeReference (для коллекций и обёрток).
     */
    @SneakyThrows
    protected <T> T parseResponse(Response response, TypeReference<T> typeReference) {
        String body = response.getBody().asString();
        Allure.addAttachment("API Response", "application/json", body);
        return objectMapper.readValue(body, typeReference);
    }

    /**
     * Прикрепляет запрос к Allure отчету.
     */
    protected void attachRequestToAllure(String requestAsString) {
        Allure.addAttachment("API Request", "application/json", requestAsString);
    }

    /**
     * Прикрепляет ответ к Allure отчету.
     */
    protected void attachResponseToAllure(String responseAsString) {
        Allure.addAttachment("API Response", "application/json", responseAsString);
    }
}
