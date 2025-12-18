package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы страницы входа
    private final By emailField = By.xpath("//input[@type='text' and @name='name']");
    private final By passwordField = By.xpath("//input[@type='password' and @name='Пароль']");
    private final By loginButton = By.xpath("//button[contains(text(),'Войти')]");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By restorePasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    // Локатор заголовка страницы для проверки загрузки
    private final By pageHeader = By.xpath("//h2[text()='Вход']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Ожидание загрузки страницы входа")
    public void waitForPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader));
    }

    @Step("Ввод email")
    public void setEmail(String email) {
        WebElement emailElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        emailElement.clear();
        emailElement.sendKeys(email);
    }

    @Step("Ввод пароля")
    public void setPassword(String password) {
        WebElement passwordElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passwordElement.clear();
        passwordElement.sendKeys(password);
    }

    @Step("Нажатие кнопки 'Войти'")
    public void clickLoginButton() {
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginBtn.click();

    }

    @Step("Нажатие ссылки 'Зарегистрироваться'")
    public void clickRegisterLink() {
        WebElement registerLinkElement = wait.until(ExpectedConditions.elementToBeClickable(registerLink));
        registerLinkElement.click();
        // УБРАЛИ JavaScript клик
    }

    @Step("Нажатие ссылки 'Восстановить пароля'")
    public void clickRestorePasswordLink() {
        WebElement restoreLink = wait.until(ExpectedConditions.elementToBeClickable(restorePasswordLink));
        restoreLink.click();
    }

    @Step("Выполнение входа")
    public void login(String email, String password) {
        waitForPageLoaded();
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }

    @Step("Проверка что находимся на странице входа")
    public boolean isLoginPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}