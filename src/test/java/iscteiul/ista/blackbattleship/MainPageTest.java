package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ex.UIAssertionError;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import java.time.Duration;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class MainPageTest {
    MainPage mainPage = new MainPage();

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        open("https://www.jetbrains.com/");
        // Fecha o banner de cookies, se aparecer
        try {
            mainPage.acceptCookiesButton.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError e) {
            // banner não apareceu — continua
        }
    }

    @Test
    public void search() {
        mainPage.searchButton.click();

        mainPage.searchInput.shouldBe(visible).sendKeys("Selenium");

        mainPage.searchInput.shouldHave(value("Selenium"));
    }

    @Test
    public void toolsMenu() {
        mainPage.productsMenu.click();

        mainPage.productsSubmenu.shouldBe(visible);
    }

    @Test
    public void navigationToAllTools() {
        mainPage.productsMenu.click();
        mainPage.findYourToolsButton.click();

        webdriver().shouldHave(urlContaining("/products/"));
    }
}