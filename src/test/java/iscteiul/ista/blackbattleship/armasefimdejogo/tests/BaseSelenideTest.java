package iscteiul.ista.blackbattleship.armasefimdejogo.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Classe base dos testes Selenide: configura o Chrome, liga o registo do Allure (passos e
 * capturas de ecrã) antes de cada teste e fecha o browser no fim.
 */
public abstract class BaseSelenideTest {

    /** Nickname usado nos jogos de teste. */
    protected static final String NICKNAME = "tester129856";

    private static final String ALLURE_LISTENER = "AllureSelenide";

    /** Configura o Selenide e o relatório Allure. */
    @BeforeEach
    void setUpBrowser() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1280x900";
        Configuration.timeout = 10_000;
        Configuration.pageLoadStrategy = "eager";
        Configuration.reportsFolder = "target/selenide-reports";
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        Configuration.browserCapabilities = options;

        SelenideLogger.addListener(ALLURE_LISTENER,
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Remove o registo do Allure e fecha o browser. */
    @AfterEach
    void closeBrowser() {
        SelenideLogger.removeListener(ALLURE_LISTENER);
        closeWebDriver();
    }
}
