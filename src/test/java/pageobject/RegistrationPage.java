package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы полей и кнопок на странице регистрации
    private final By nameField = By.xpath(".//fieldset[1]//input");
    private final By emailField = By.xpath(".//fieldset[2]//input");
    private final By passwordField = By.xpath(".//fieldset[3]//input");
    private final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private final By passwordError = By.xpath("/html/body/div/div/main/div/form/fieldset[3]/div/p");
    private final By loginLink = By.xpath(".//a[text()='Войти']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Заполнить поле 'Имя'")// Метод заполнения поля "Имя"
    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Заполнить поле 'Email'")// Метод заполнения поля "Email"
    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Заполнить поле 'Пароль'")// Метод заполнения поля "Пароль"
    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Клик по кнопке 'Зарегистрироваться'") // Метод клика по кнопке "Зарегистрироваться"
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Получаем текст ошибки при вводе некорректного пароля")// Метод получения текста ошибки пароля
    public String getPasswordErrorText() {
        return driver.findElement(passwordError).getText();
    }

    @Step("Клик по кнопке 'Войти'")// Метод клика по ссылке "Войти"
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Заполняем все поля при регистарции") // Метод полной регистрации
    public void register(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegisterButton();
    }
    @Step("Ожидание загрузки страницы регистрации")
    public void waitForPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='Регистрация']")));
    }
}