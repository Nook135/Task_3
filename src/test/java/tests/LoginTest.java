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
import pageobject.RegistrationPage;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(AllureJunit5.class)
public class LoginTest extends BaseTest {

    private User testUser;
    private UserApiClient userApiClient;
    private String accessToken;

    @BeforeEach
    public void setUpUser() {
        userApiClient = new UserApiClient();

        // Создаем тестового пользователя через API
        testUser = UserGenerator.getRandomUser();
        var createResponse = userApiClient.createUser(testUser);

        // обработка ответа
        assertEquals(200, createResponse.statusCode(),
                "Пользователь должен быть успешно создан через API");

        accessToken = userApiClient.extractAccessToken(createResponse);
        assertNotNull(accessToken, "Access token должен быть получен");
    }

    @AfterEach
    public void tearDownUser() {
        // Удаляем пользователя после теста
        if (accessToken != null) {
            try {
                userApiClient.deleteUser(accessToken);
            } catch (Exception e) {
                System.err.println("Ошибка при удалении пользователя: " + e.getMessage());
            }
        }
    }

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной")
    @Description("Проверка входа с созданным через API пользователем")
    public void loginViaMainPageButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 1. Ждем загрузку главной страницы
        wait.until(ExpectedConditions.urlContains(BASE_URL.replace("https://", "")));

        // 2. Кликаем на кнопку "Войти в аккаунт"
        mainPage.clickLoginButton();

        // 3. Ждем загрузку страницы входа
        loginPage.waitForPageLoaded();
        assertTrue(loginPage.isLoginPageDisplayed(),
                "После клика должна открыться страница входа");

        // 4. Заполняем форму логина
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        // 5. Проверяем успешный вход
        wait.until(ExpectedConditions.urlContains("stellarburgers.education-services.ru"));

        // 6. проверка - отображается ли кнопка заказа
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(),'Оформить заказ')]")));

        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После входа должна отображаться кнопка 'Оформить заказ'");
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    @Description("Неавторизованный пользователь при клике на 'Личный кабинет' перенаправляется на страницу входа")
    public void loginViaPersonalAccountButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 1. Ждем загрузку главной страницы
        wait.until(ExpectedConditions.urlContains(BASE_URL.replace("https://", "")));

        // 2. Кликаем на кнопку "Личный кабинет"
        mainPage.clickPersonalAccountButton();

        // 3. Проверяем перенаправление на страницу входа
        loginPage.waitForPageLoaded();
        assertTrue(driver.getCurrentUrl().contains("/login"),
                "Неавторизованный пользователь должен быть перенаправлен на страницу входа");

        // 4. Заполняем форму входа
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        // 5. Проверяем успешный вход
        wait.until(ExpectedConditions.urlContains("stellarburgers.education-services.ru"));
        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После входа должна отображаться кнопка 'Оформить заказ'");

        // 6. Проверяем что теперь можно зайти в личный кабинет
        mainPage.clickPersonalAccountButton();

        // 7. Проверяем перенаправление в личный кабинет
        wait.until(ExpectedConditions.urlContains("/account/profile"));
        assertTrue(driver.getCurrentUrl().contains("/account/profile"),
                "После входа клик на 'Личный кабинет' должен открывать профиль");
    }
    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Неавторизованный пользователь может перейти на вход со страницы регистрации")
    public void loginViaRegistrationFormButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegistrationPage registrationPage = new RegistrationPage(driver);

        // 1. Переходим на страницу регистрации через главную
        mainPage.clickLoginButton();
        loginPage.waitForPageLoaded();

        // 2. Кликаем на ссылку "Зарегистрироваться"
        loginPage.clickRegisterLink();

        // 3. Ждем загрузку страницы регистрации
        wait.until(ExpectedConditions.urlContains("/register"));

        // 4. Кликаем на кнопку "Войти" на странице регистрации
        registrationPage.clickLoginLink();

        // 5. Проверяем что открылась страница входа
        wait.until(ExpectedConditions.urlContains("/login"));
        loginPage.waitForPageLoaded();
        assertTrue(loginPage.isLoginPageDisplayed(),
                "Должна открыться страница входа");

        // 6. Входим с созданными учетными данными
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        // 7. Проверяем успешный вход
        wait.until(ExpectedConditions.urlContains(BASE_URL));
        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После входа должна отображаться кнопка 'Оформить заказ'");
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка перехода на страницу входа со страницы восстановления пароля")
    public void loginViaForgotPasswordFormButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 1. Открываем главную и кликаем "Войти в аккаунт"
        wait.until(ExpectedConditions.urlContains(BASE_URL));
        mainPage.clickLoginButton();

        // 2. Ждем загрузку страницы входа
        loginPage.waitForPageLoaded();

        // 3. На странице входа кликаем "Восстановить пароль"
        loginPage.clickRestorePasswordLink();

        // 4. Ждем загрузку страницы восстановления пароля
        wait.until(ExpectedConditions.urlContains("/forgot-password"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'Восстановление пароля')]")));

        // 5. На странице восстановления пароля кликаем "Войти"
        driver.findElement(By.xpath("//a[text()='Войти']")).click();

        // 6. Проверяем что вернулись на страницу входа
        wait.until(ExpectedConditions.urlContains("/login"));
        loginPage.waitForPageLoaded();
        assertTrue(loginPage.isLoginPageDisplayed(),
                "Должна открыться страница входа");

        // 7. Входим с тестовыми данными
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        // 8. Проверяем успешный вход
        wait.until(ExpectedConditions.urlContains(BASE_URL));
        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После входа должна отображаться кнопка 'Оформить заказ'");
    }
}