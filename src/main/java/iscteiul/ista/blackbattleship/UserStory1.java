package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object da página inicial do Battleship (US1).
 * <p>
 * US1 – Como visitante, quero ver na página inicial as opções de jogo
 * (amigo, robot, online, torneio) para escolher como jogar.
 * <p>
 * Os localizadores foram gravados com o Selenium IDE
 * (cenário UserStoryTest1 do ficheiro TestSuite_129881.side).
 *
 * @author Rafael Passinhas (129881)
 */
public class UserStory1 extends BasePage {

    private static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Play with a friend". */
    private final By playWithFriendButton = By.cssSelector(".w-100:nth-child(1) .flex-grow-1");

    /** Botão "Play vs robot". */
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    /** Botão "Create tournament". */
    private final By createTournamentButton = By.cssSelector(".position-relative > .front");

    /** Botão "Play online with a random player". */
    private final By playOnlineButton = By.cssSelector(".btn-secondary:nth-child(2)");

    /** @param driver browser usado no teste */
    public UserStory1(WebDriver driver) {
        super(driver);
    }

    /** Abri a página inicial do Battleship (e fecha o aviso de consentimento, se aparecer). */
    public void open() {
        driver.get(URL);
        closeConsentBanner();
    }

    /**
     * Verifiquei a opção "Play with a friend".
     *
     * @return o texto do botão
     */
    public String playWithFriendText() {
        pause();
        return visible(playWithFriendButton).getText();
    }

    /**
     * Verifiquei a opção "Play vs robot".
     *
     * @return o texto do botão
     */
    public String playVsRobotText() {
        pause();
        return visible(playVsRobotButton).getText();
    }

    /**
     * Verifiquei a opção "Create tournament".
     *
     * @return o texto do botão
     */
    public String createTournamentText() {
        pause();
        return visible(createTournamentButton).getText();
    }

    /**
     * Verifiquei a opção "Play online with a random player".
     * O texto do botão está em duas linhas, por isso as quebras de linha
     * são substituídas por espaços.
     *
     * @return o texto do botão numa só linha
     */
    public String playOnlineText() {
        pause();
        return visible(playOnlineButton).getText().replaceAll("\\s+", " ").trim();
    }
}