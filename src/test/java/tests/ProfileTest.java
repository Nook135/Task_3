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
import org.openqa.selenium.support.ui.ExpectedConditions;
import pageobject.MainPage;
import pageobject.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class ProfileTest extends BaseTest {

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
    @DisplayName("Переход в личный кабинет по клику на 'Личный кабинет'")
    @Description("Проверка что авторизованный пользователь может перейти в личный кабинет")
    public void goToPersonalAccountTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 1. Логинимся
        mainPage.clickLoginButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());
        wait.until(ExpectedConditions.urlToBe(BASE_URL));

        // 2. Кликаем на "Личный кабинет"
        mainPage.clickPersonalAccountButton();

        // 3. Проверяем что открылась страница профиля
        wait.until(ExpectedConditions.urlContains("account/profile"));
        assertTrue(driver.getCurrentUrl().contains("account/profile"),
                "Должна открыться страница профиля в личном кабинете");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на 'Конструктор'")
    @Description("Проверка что из личного кабинета можно вернуться в конструктор")
    public void goFromProfileToConstructorViaConstructorButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 1. Логинимся и переходим в личный кабинет
        mainPage.clickLoginButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());
        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        mainPage.clickPersonalAccountButton();
        wait.until(ExpectedConditions.urlContains("account/profile"));

        // 2. Кликаем на "Конструктор"
        mainPage.clickConstructorButton();

        // 3. Проверяем что вернулись на главную (конструктор)
        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        assertTrue(mainPage.isOrderButtonDisplayed(),
                "Должна отображаться кнопка 'Оформить заказ' на главной");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип")
    @Description("Проверка что из личного кабинета можно вернуться по логотипу")
    public void goFromProfileToConstructorViaLogoTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 1. Логинимся и переходим в личный кабинет
        mainPage.clickLoginButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());
        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        mainPage.clickPersonalAccountButton();
        wait.until(ExpectedConditions.urlContains("account/profile"));

        // 2. Кликаем на логотип
        mainPage.clickLogo();

        // 3. Проверяем что вернулись на главную
        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        assertTrue(mainPage.isOrderButtonDisplayed(),
                "Должна отображаться кнопка 'Оформить заказ' на главной");
    }
}