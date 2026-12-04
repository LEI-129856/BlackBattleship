package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object das secções de regras e perguntas frequentes do Battleship (US2).
 * <p>
 * US2 – Como visitante, quero ler as regras e as perguntas frequentes
 * para perceber como se joga.
 * <p>
 * Os localizadores foram gravados com o Selenium IDE
 * (cenário UserStoryTest2 do ficheiro TestSuite_129881.side).
 * Usam-se os localizadores XPath por texto sugeridos pelo Selenium IDE,
 * que não dependem da posição dos elementos na página.
 *
 * @author Rafael Passinhas (129881)
 */
public class UserStory2 extends BasePage {

    private static final String URL = "https://papergames.io/en/battleship";

    /** Título da secção das regras. */
    private final By rulesTitle = By.xpath("//h2[contains(.,'Rules of Battleship game online')]");

    /** Título da secção de perguntas frequentes. */
    private final By faqTitle = By.xpath("//h2[contains(.,'Frequently asked questions')]");

    /** Pergunta "How many ships are in Battleship?". */
    private final By shipsQuestion = By.xpath("//h3[contains(.,'How many ships are in Battleship?')]");

    /** @param driver browser usado no teste */
    public UserStory2(WebDriver driver) {
        super(driver);
    }

    /** Abri a página inicial do Battleship (e fecha o aviso de consentimento, se aparecer). */
    public void open() {
        driver.get(URL);
        closeConsentBanner();
    }

    /**
     * Faz scroll até ao elemento, como um utilizador faria para o ler,
     * e devolve o seu texto.
     *
     * @param locator localizador do elemento
     * @return o texto do elemento
     */
    private String scrollAndRead(By locator) {
        WebElement element = visible(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        pause();
        return element.getText().trim();
    }

    /**
     * Verifiquei a secção das regras do jogo.
     *
     * @return o título da secção das regras
     */
    public String rulesTitleText() {
        return scrollAndRead(rulesTitle);
    }

    /**
     * Verifiquei a secção de perguntas frequentes.
     *
     * @return o título da secção de perguntas frequentes
     */
    public String faqTitleText() {
        return scrollAndRead(faqTitle);
    }

    /**
     * Verifiquei a pergunta sobre o número de navios.
     *
     * @return o texto da pergunta
     */
    public String shipsQuestionText() {
        return scrollAndRead(shipsQuestion);
    }
}