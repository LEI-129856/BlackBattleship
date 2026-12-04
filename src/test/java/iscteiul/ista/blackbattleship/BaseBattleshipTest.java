package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Classe base das classes de teste: abre o Chrome antes de cada teste e fecha-o no fim.
 * O Selenium Manager (incluído no Selenium 4) trata de descarregar o ChromeDriver adequado.
 */
public abstract class BaseBattleshipTest {

    /** Nickname usado nos jogos de teste. */
    protected static final String NICKNAME = "tester129856";

    protected WebDriver driver;

    /** Cria o WebDriver (Chrome, janela 1280x900). */
    protected WebDriver newDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1280,900", "--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        return driver;
    }

    /** Fecha o browser. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
