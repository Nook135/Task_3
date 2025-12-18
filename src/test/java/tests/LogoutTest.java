package tests;

import client.UserApiClient;
import helpers.UserGenerator;
import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import models.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pageobject.MainPage;
import pageobject.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class LogoutTest extends BaseTest {

    private User testUser;
    private UserApiClient userApiClient;
    private String accessToken;

    @BeforeEach
    public void setUpUser() {
        userApiClient = new UserApiClient();

        // Создаем тестового пользователя через API
        testUser = UserGenerator.getRandomUser();
        var createResponse = userApiClient.createUser(testUser);

        if (createResponse.statusCode() == 200) {
            accessToken = userApiClient.extractAccessToken(createResponse);
        }
    }

    @AfterEach
    public void tearDownUser() {
        // Удаляем пользователя после теста
        if (accessToken != null) {
            userApiClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Выход из аккаунта по кнопке 'Выйти' в личном кабинете")
    @Description("Проверка что пользователь может выйти из системы")
    public void logoutFromPersonalAccountTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 1. Логинимся и переходим в личный кабинет
        mainPage.clickLoginButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());
        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        mainPage.clickPersonalAccountButton();
        wait.until(ExpectedConditions.urlContains("account/profile"));

        // 2. Кликаем на кнопку "Выйти"
        driver.findElement(By.xpath(".//button[text()='Выход']")).click();

        // 3. Проверяем что вышли (редирект на страницу входа)
        wait.until(ExpectedConditions.urlContains("login"));
        assertTrue(driver.getCurrentUrl().contains("login"),
                "После выхода должна открыться страница входа");
    }
}