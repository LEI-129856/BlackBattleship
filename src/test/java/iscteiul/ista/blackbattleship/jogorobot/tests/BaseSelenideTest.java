package iscteiul.ista.blackbattleship.jogorobot.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Classe base dos testes Selenide da suite "Jogo contra o robot": configura o
 * Chrome, liga o registo do Allure (passos e capturas de ecrã) e fecha o browser
 * no fim de cada teste.
 */
public abstract class BaseSelenideTest {

    private static final String ALLURE = "AllureSelenideJogoRobot";

    /** Configura o Selenide e o Allure antes de cada teste. */
    @BeforeEach
    void configurarBrowser() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1366x900";
        Configuration.timeout = 15_000;
        Configuration.reportsFolder = "target/selenide-reports";
        SelenideLogger.addListener(ALLURE,
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Desliga o Allure e fecha o browser depois de cada teste. */
    @AfterEach
    void fecharBrowser() {
        SelenideLogger.removeListener(ALLURE);
        closeWebDriver();
    }

    /** @return um nickname novo para cada jogo */
    protected static String novoNickname() {
        return "Marinheiro" + (1000 + (int) (Math.random() * 9000));
    }
}
