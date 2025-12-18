package tests;

import helpers.UserGenerator;
import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageobject.MainPage;
import pageobject.LoginPage;
import pageobject.RegistrationPage;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class RegistrationTest extends BaseTest {

    private String testEmail;
    private String testPassword;
    private String testName;
    private WebDriverWait wait;

    @BeforeEach
    public void generateTestData() {
        testName = UserGenerator.generateName();
        testEmail = UserGenerator.generateEmail();
        testPassword = UserGenerator.generatePassword();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Проверка успешной регистрации нового пользователя")
    public void successfulRegistrationTest() {
        // ждем открытия страницы
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Открываем главную
        MainPage mainPage = new MainPage(driver);

        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        // Переходим на страницу входа
        mainPage.clickLoginButton();

        // Переходим на регистрацию
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        // Регистрируем пользователя
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.register(testName, testEmail, testPassword);

        // Ждём перехода на страницу входа и проверяем URL
        wait.until(ExpectedConditions.urlContains("login"));
        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("login"),
                "После регистрации должна открыться страница входа");

        // Входим
        LoginPage loginPageAfterRegistration = new LoginPage(driver);
        loginPageAfterRegistration.setEmail(testEmail);
        loginPageAfterRegistration.setPassword(testPassword);
        loginPageAfterRegistration.clickLoginButton();

        // Ждём перехода на главную и проверяем URL
        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        String urlAfterLogin = driver.getCurrentUrl();
        boolean isOnMainPage = urlAfterLogin.equals(BASE_URL);


        assertTrue(isOnMainPage,
                "После входа должны быть на главной странице");
    }

    @Test
    @DisplayName("Ошибка при некорректном пароле")
    @Description("Проверка отображения ошибки при вводе пароля менее 6 символов")
    public void registrationWithShortPasswordErrorTest() {
        // Открываем главную
        MainPage mainPage = new MainPage(driver);

        // Переходим на страницу входа
        mainPage.clickLoginButton();

        // Переходим на регистрацию
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        // Заполняем форму с паролем из 5 символов
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.setName(testName);
        registrationPage.setEmail(testEmail);
        registrationPage.setPassword("12345"); // 5 символов

        // Нажимаем кнопку "Зарегистрироваться"
        registrationPage.clickRegisterButton();

        // Проверяем текст ошибки
        String errorText = registrationPage.getPasswordErrorText();
        assertEquals("Некорректный пароль", errorText);

        // Проверяем что остались на странице регистрации
        assertTrue(driver.getCurrentUrl().contains("register"));
    }
}