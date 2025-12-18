package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pageobject.ConstructorPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу 'Булки' в конструкторе")
    @Description("Проверка что клик по разделу 'Булки' работает")
    public void goToBunsSectionTest() {
        ConstructorPage constructorPage = new ConstructorPage(driver);

        // Открываем главную страницу
        wait.until(ExpectedConditions.urlToBe(BASE_URL));

        // Переходим на вкладку "Булки"
        constructorPage.clickBunsTab();

        // Проверяем что вкладка активна
        assertTrue(constructorPage.isBunsTabActive(),
                "Раздел 'Булки' должен быть активным");
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы' в конструкторе")
    @Description("Проверка что клик по разделу 'Соусы' работает")
    public void goToSaucesSectionTest() {
        ConstructorPage constructorPage = new ConstructorPage(driver);

        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        constructorPage.clickSaucesTab();
        assertTrue(constructorPage.isSaucesTabActive(),
                "Раздел 'Соусы' должен быть активным");
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки' в конструкторе")
    @Description("Проверка что клик по разделу 'Начинки' работает")
    public void goToFillingsSectionTest() {
        ConstructorPage constructorPage = new ConstructorPage(driver);

        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        constructorPage.clickFillingsTab();
        assertTrue(constructorPage.isFillingsTabActive(),
                "Раздел 'Начинки' должен быть активным");
    }
}