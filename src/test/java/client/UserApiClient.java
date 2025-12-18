package client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.User;
import static io.restassured.RestAssured.given;


public class UserApiClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api/";

    @Step("Создать пользователя через API")
    public Response createUser(User user) {
        return given()
                .header("Content-type", "application/json")
                .baseUri(BASE_URL)
                .body(user)
                .when()
                .post("auth/register");
    }

    @Step("Удалить пользователя через API")
    public Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .baseUri(BASE_URL)
                .when()
                .delete("auth/user");
    }

    @Step("Авторизовать пользователя через API")
    public Response login(User user) {
        return given()
                .header("Content-type", "application/json")
                .baseUri(BASE_URL)
                .body(user)
                .when()
                .post("auth/login");
    }

    @Step("Получить accessToken из ответа")
    public String extractAccessToken(Response response) {
        return response.then().extract().path("accessToken");
    }
}