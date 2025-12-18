package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ConstructorPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы разделов конструктора
    private final By bunsTab = By.xpath("//div[span[text()='Булки']]");
    private final By saucesTab = By.xpath("//div[span[text()='Соусы']]");
    private final By fillingsTab = By.xpath("//div[span[text()='Начинки']]");

    public ConstructorPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickBunsTab() {
        WebElement element = driver.findElement(bunsTab);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        wait.until(ExpectedConditions.attributeContains(element, "class", "current"));
    }

    public void clickSaucesTab() {
        WebElement element = driver.findElement(saucesTab);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        wait.until(ExpectedConditions.attributeContains(element, "class", "current"));
    }

    public void clickFillingsTab() {
        WebElement element = driver.findElement(fillingsTab);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        wait.until(ExpectedConditions.attributeContains(element, "class", "current"));
    }

    public boolean isBunsTabActive() {
        return driver.findElement(bunsTab).getAttribute("class").contains("current");
    }

    public boolean isSaucesTabActive() {
        return driver.findElement(saucesTab).getAttribute("class").contains("current");
    }

    public boolean isFillingsTabActive() {
        return driver.findElement(fillingsTab).getAttribute("class").contains("current");
    }
}