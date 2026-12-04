package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object do jogo online com um adversário aleatório (US12).
 * <p>
 * US12 – Como jogador, quero jogar online com um adversário aleatório.
 * <p>
 * Os localizadores foram gravados com o Selenium IDE
 * (cenário UserStoryTest12 do ficheiro TestSuite_129881.side).
 * Como a procura de adversário pode demorar, a espera pela partida
 * é mais longa do que as restantes.
 *
 * @author Rafael Passinhas (129881)
 */
public class UserStory12 extends BasePage {

    private static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo para o site encontrar um adversário. */
    private static final Duration MATCHMAKING_TIMEOUT = Duration.ofSeconds(60);

    /** Botão "Play online with a random player" da página inicial. */
    private final By playOnlineButton = By.cssSelector(".btn-secondary:nth-child(2)");

    /** Campo do nickname (janela de registo como convidado). */
    private final By nicknameInput = By.cssSelector(".input-xl");

    /** Botão "Continue" da janela do nickname. */
    private final By continueButton = By.xpath("//button[contains(.,'Continue')]");

    /** Casas do tabuleiro de jogo. */
    private final By boardCells = By.cssSelector(".intersection");

    /** Nome do adversário, mostrado no topo da partida. */
    private final By opponentName = By.cssSelector(".text-end > .text-truncate");

    /** @param driver browser usado no teste */
    public UserStory12(WebDriver driver) {
        super(driver);
    }

    /** Abri a página inicial do Battleship (e fecha o aviso de consentimento, se aparecer). */
    public void open() {
        driver.get(URL);
        closeConsentBanner();
    }

    /** Cliquei em "Play online with a random player". */
    public void clickPlayOnline() {
        click(playOnlineButton);
    }

    /**
     * Escreve e confirma o nickname, caso o site o peça.
     * <p>
     * A janela do nickname só aparece a quem ainda não escolheu um nickname
     * neste browser; se não aparecer em poucos segundos, o passo é ignorado.
     *
     * @param nickname nickname do jogador convidado
     */
    public void enterNicknameIfAsked(String nickname) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
        } catch (TimeoutException e) {
            return; // o nickname já estava definido
        }
        pause();
        visible(nicknameInput).sendKeys(nickname);
        click(continueButton);
    }

    /**
     * Verifiquei que o tabuleiro do jogo é apresentado.
     * Espera (até 60 segundos) que o site encontre um adversário e mostre o tabuleiro.
     *
     * @return o número de casas do tabuleiro apresentadas
     */
    public int waitForBoard() {
        return new WebDriverWait(driver, MATCHMAKING_TIMEOUT)
                .until(ExpectedConditions.presenceOfAllElementsLocatedBy(boardCells))
                .size();
    }

    /**
     * Verifiquei que foi encontrado um adversário.
     * O nome muda em cada partida, por isso só se devolve o texto mostrado.
     *
     * @return o nome do adversário
     */
    public String opponentNameText() {
        WebElement name = new WebDriverWait(driver, MATCHMAKING_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(opponentName));
        pause();
        return name.getText().trim();
    }
}