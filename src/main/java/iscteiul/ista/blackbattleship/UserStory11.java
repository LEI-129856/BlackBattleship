package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object do convite para jogar com um amigo (US11).
 * <p>
 * US11 – Como jogador, quero criar um link para jogar com um amigo
 * sem precisar de conta.
 * <p>
 * Os localizadores foram gravados com o Selenium IDE
 * (cenário UserStoryTest11 do ficheiro TestSuite_129881.side).
 *
 * @author Rafael Passinhas (129881)
 */
public class UserStory11 extends BasePage {

    private static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Play with a friend" da página inicial. */
    private final By playWithFriendButton = By.cssSelector(".w-100:nth-child(1) .flex-grow-1");

    /** Campo do nickname (janela de registo como convidado). */
    private final By nicknameInput = By.cssSelector(".input-xl");

    /** Botão "Continue" da janela do nickname. */
    private final By continueButton = By.xpath("//button[contains(.,'Continue')]");

    /** Link de convite gerado para o amigo. */
    private final By inviteLink = By.cssSelector(".copy-text > span");

    /** Mensagem "Share this link with a friend". */
    private final By shareMessage = By.cssSelector(".display-6");

    /** @param driver browser usado no teste */
    public UserStory11(WebDriver driver) {
        super(driver);
    }

    /** Abri a página inicial do Battleship (e fecha o aviso de consentimento, se aparecer). */
    public void open() {
        driver.get(URL);
        closeConsentBanner();
    }

    /** Cliquei em "Play with a friend". */
    public void clickPlayWithFriend() {
        click(playWithFriendButton);
    }

    /**
     * Escrevi o nickname e confirmei o nickname.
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
     * Verifiquei que o link de convite é apresentado.
     *
     * @return o link de convite
     */
    public String inviteLinkText() {
        pause();
        return visible(inviteLink).getText().trim();
    }

    /**
     * Verifiquei a mensagem "Share this link with a friend".
     *
     * @return o texto da mensagem
     */
    public String shareMessageText() {
        return visible(shareMessage).getText().trim();
    }
}