package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class MainPageTest {
    MainPage mainPage = new MainPage();

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        open("https://www.jetbrains.com/");
        sleep(1500);
        mainPage.closeCookiesBanner();
    }

    @Test
    public void search() {
        mainPage.searchButton.click();

        mainPage.searchInput.shouldBe(visible).sendKeys("Selenium");
        mainPage.searchInput.shouldHave(value("Selenium"));

        mainPage.searchInput.pressEnter();
        webdriver().shouldHave(urlContaining("s=full"));
    }

    @Test
    public void toolsMenu() {
        mainPage.toolsMenu.click();

        mainPage.subMenu.shouldBe(visible);
    }

    @Test
    public void navigationToAllTools() {
        mainPage.toolsMenu.click();
        mainPage.findYourToolsButton.click();

        webdriver().shouldHave(urlContaining("/products/"));

        assertEquals("All Developer Tools and Products by JetBrains", Selenide.title());
    }
}
