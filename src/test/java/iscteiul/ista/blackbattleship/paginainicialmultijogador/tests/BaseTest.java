package iscteiul.ista.blackbattleship.paginainicialmultijogador.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Configuração comum aos testes da suite "Página inicial e multijogador":
 * Chrome em inglês, tempos de espera do Selenide e ligação ao Allure.
 *
 * @author Rafael Passinhas (129881)
 */
public abstract class BaseTest {

    /** Configura o Selenide e regista o listener do Allure (passos e capturas de ecrã). */
    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1400x900";
        Configuration.timeout = 15000;
        Configuration.pageLoadTimeout = 30000;
        Configuration.browserCapabilities = new ChromeOptions().addArguments("--lang=en");
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
