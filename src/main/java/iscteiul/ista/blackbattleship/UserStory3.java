package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object da user story US3 - Definir um nickname.
 * <p>
 * Representa a página inicial do Battleship (papergames.io) e a janela
 * "Who are you?" onde o jogador escolhe o nickname antes de jogar.
 */
public class UserStory3 {

    /** Endereço da página inicial do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//main//button[contains(., 'Play vs robot')]")
    private WebElement playVsRobotButton;

    @FindBy(css = "mat-dialog-container input[formcontrolname='username']")
    private WebElement nicknameInput;

    @FindBy(css = "mat-dialog-container button[type='submit']")
    private WebElement continueButton;

    @FindBy(css = "app-room-players .text-truncate")
    private List<WebElement> playerNames;

    /**
     * Cria a página e inicializa os elementos com a PageFactory.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página inicial do jogo. */
    public void abrir() {
        driver.get(URL);
    }

    /** Recusa o aviso de cookies/consentimento, se aparecer. */
    public void recusarCookies() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(By.cssSelector(".fc-cta-do-not-consent")))
                    .click();
        } catch (Exception e) {
            // o aviso nem sempre aparece
        }
    }

    /** Carrega no botão "Play vs robot". */
    public void carregarJogarContraRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
    }

    /**
     * Indica se a janela para escolher o nickname está visível.
     *
     * @return true se o campo do nickname estiver visível
     */
    public boolean janelaNicknameVisivel() {
        return wait.until(ExpectedConditions.visibilityOf(nicknameInput)).isDisplayed();
    }

    /**
     * Escreve o nickname no campo da janela "Who are you?".
     *
     * @param nickname o nickname a usar
     */
    public void escreverNickname(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        nicknameInput.clear();
        nicknameInput.sendKeys(nickname);
    }

    /** Carrega no botão "Continue" para confirmar o nickname. */
    public void confirmarNickname() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    /**
     * Indica se o botão "Continue" está ativo (o nickname é válido).
     *
     * @return true se o formulário do nickname for válido
     */
    public boolean nicknameValido() {
        WebElement form = driver.findElement(By.cssSelector("mat-dialog-container form"));
        return form.getAttribute("class").contains("ng-valid");
    }

    /**
     * Espera que o jogo abra e devolve o nome do jogador mostrado no topo.
     *
     * @return o nickname do jogador atual
     */
    public String nomeDoJogador() {
        wait.until(ExpectedConditions.urlContains("/r/"));
        wait.until(ExpectedConditions.visibilityOfAllElements(playerNames));
        return playerNames.get(0).getText().trim();
    }
}
