package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.ex.ElementNotFound;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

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
        closeCookieBanner();
    }

    // o aviso de cookies tapa a página, mas nem sempre aparece
    private void closeCookieBanner() {
        try {
            mainPage.denyCookiesButton.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (ElementNotFound e) {
            // sem aviso, não há nada a fechar
        }
    }

    @Test
    public void search() {
        mainPage.searchButton.click();

        mainPage.searchInput.shouldBe(visible).sendKeys("Selenium");
        mainPage.fullSearchButton.click();

        mainPage.searchInput.shouldHave(attribute("value", "Selenium"));
    }

    @Test
    public void toolsMenu() {
        mainPage.toolsMenu.click();

        mainPage.toolsSubmenu.shouldBe(visible);
    }

    @Test
    public void navigationToAllTools() {
        mainPage.toolsMenu.click();
        mainPage.findYourToolsButton.shouldBe(visible).click();

        mainPage.productsPageTitle.shouldHave(text("Find the right tool"));

        assertEquals("All Developer Tools and Products by JetBrains", Selenide.title());
    }
}
