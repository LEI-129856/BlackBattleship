package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object base para o jogo Battleship em <a href="https://papergames.io/en/battleship">papergames.io</a>.
 * <p>
 * Contém as operações comuns a todos os cenários de teste (aceitar/recusar cookies, definir o
 * nickname, iniciar um jogo contra o robot, disparar sobre o tabuleiro adversário, escolher armas).
 * Todos os localizadores CSS/XPath ficam nesta hierarquia, de modo que uma alteração ao HTML do
 * site só obriga a alterar estas classes e não as classes de teste.
 */
public class BattleshipPage {

    /** Endereço da página de entrada do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Índices dos botões de armas, pela ordem em que surgem no ecrã. */
    public static final int WEAPON_SIMPLE = 0;
    public static final int WEAPON_BIG = 1;
    public static final int WEAPON_RAIN = 2;
    public static final int WEAPON_NUCLEAR = 3;

    private static final By CONSENT_DECLINE = By.cssSelector(".fc-cta-do-not-consent");
    private static final By PLAY_VS_ROBOT = By.xpath("//button[contains(normalize-space(.),'Play vs robot')]");
    private static final By NICKNAME_INPUT = By.cssSelector("input[placeholder='Nickname']");
    private static final By NICKNAME_CONTINUE = By.xpath("//button[normalize-space()='Continue']");
    private static final By MY_TURN_BANNER = By.xpath("//*[normalize-space(text())='Attack your opponent!']");
    private static final By OPPONENT_BOARD = By.cssSelector(".opponent table.table-board");
    private static final By WEAPON_BUTTONS = By.cssSelector(".weapon-button");
    private static final By GIFT = By.cssSelector(".opponent .gift");
    private static final By RESIGN_BUTTON = By.xpath("//button[normalize-space()='Resign' or normalize-space()='Abort game']");
    private static final By RESIGN_CONFIRM = By.cssSelector("mat-dialog-container button.btn-danger");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * @param driver o WebDriver já iniciado (o browser é gerido pela classe de teste)
     */
    public BattleshipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ------------------------------------------------------------------ entrada no jogo

    /** Abre a página inicial do jogo e recusa o aviso de cookies, se aparecer. */
    public void open() {
        driver.get(URL);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(6))
                    .until(ExpectedConditions.elementToBeClickable(CONSENT_DECLINE)).click();
        } catch (TimeoutException ignored) {
            // o aviso de cookies nem sempre é mostrado
        }
    }

    /**
     * Inicia um jogo contra o robot. Se for pedido um nickname (primeira utilização), usa o indicado.
     *
     * @param nickname nickname a usar se o site o pedir
     */
    public void startGameVsRobot(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT)).click();
        List<WebElement> nick = new WebDriverWait(driver, Duration.ofSeconds(4))
                .until(d -> d.findElements(NICKNAME_INPUT).isEmpty() && !d.getCurrentUrl().contains("/r/")
                        ? null : d.findElements(NICKNAME_INPUT));
        if (!nick.isEmpty()) {
            nick.get(0).sendKeys(nickname);
            driver.findElement(NICKNAME_CONTINUE).click();
            wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT)).click();
        }
        wait.until(ExpectedConditions.urlContains("/r/"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(OPPONENT_BOARD));
    }

    // ------------------------------------------------------------------ turnos e tiros

    /** Espera até ser a vez do jogador (aparece "Attack your opponent!"). */
    public void waitForMyTurn() {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(d -> !d.findElements(MY_TURN_BANNER).isEmpty() && d.findElement(MY_TURN_BANNER).isDisplayed());
    }

    /** @return {@code true} se for neste momento a vez do jogador */
    public boolean isMyTurn() {
        List<WebElement> banner = driver.findElements(MY_TURN_BANNER);
        return !banner.isEmpty() && banner.get(0).isDisplayed();
    }

    /** Devolve a célula (linha, coluna) do tabuleiro do adversário, com índices de 0 a 9. */
    public WebElement cell(int row, int col) {
        return driver.findElement(By.cssSelector(".opponent td.cell-" + row + "-" + col));
    }

    /**
     * Dispara sobre a célula indicada com a arma atualmente selecionada.
     * <p>
     * O site ignora cliques dados durante animações (por exemplo "Game started!") ou quando um
     * anúncio tapa o tabuleiro, por isso o clique é repetido (alternando entre clique normal e
     * clique via JavaScript) até a célula ficar marcada ou se esgotarem as tentativas.
     */
    public void fireAt(int row, int col) {
        for (int attempt = 0; attempt < 5; attempt++) {
            WebElement td = cell(row, col);
            if (attempt % 2 == 0) {
                try {
                    td.click();
                } catch (ElementClickInterceptedException e) {
                    jsClick(td);
                }
            } else {
                jsClick(td);
            }
            try {
                new WebDriverWait(driver, Duration.ofSeconds(3)).until(d -> isShot(row, col));
                return;
            } catch (TimeoutException ignored) {
                // tenta outra vez
            }
        }
    }

    private void jsClick(WebElement td) {
        ((JavascriptExecutor) driver).executeScript(
                "var t=arguments[0].querySelector('svg')||arguments[0];"
                        + "t.dispatchEvent(new MouseEvent('click',{bubbles:true}))", td);
    }

    /** @return {@code true} se a célula mostra uma falha (água) */
    public boolean isMiss(int row, int col) {
        return !cell(row, col).findElements(By.cssSelector(".no-hit")).isEmpty();
    }

    /** @return {@code true} se a célula mostra um acerto (fogo ou caveira de navio afundado) */
    public boolean isHit(int row, int col) {
        return !cell(row, col).findElements(By.cssSelector(".hit")).isEmpty();
    }

    /** @return {@code true} se a célula já foi atingida (acerto ou falha) */
    public boolean isShot(int row, int col) {
        return isHit(row, col) || isMiss(row, col);
    }

    /**
     * Espera até a célula ficar marcada e devolve se foi um acerto.
     * <p>
     * Logo a seguir ao clique a célula pode mostrar brevemente o estado "falha" antes de o site
     * confirmar o acerto (fogo). Por isso, depois de marcada, espera-se até 2 segundos pelo fogo
     * antes de concluir que foi uma falha.
     */
    public boolean waitForShotResult(int row, int col) {
        wait.until(d -> isShot(row, col));
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2)).until(d -> isHit(row, col));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ------------------------------------------------------------------ armas

    /** Seleciona a arma indicada (ver constantes {@code WEAPON_*}). */
    public void selectWeapon(int weapon) {
        weaponButtons().get(weapon).click();
    }

    /** @return {@code true} se a arma indicada está selecionada */
    public boolean isWeaponSelected(int weapon) {
        return weaponButtons().get(weapon).getAttribute("class").contains("is-selected");
    }

    /** @return o número de munições da arma indicada (0 se não houver contador) */
    public int weaponCount(int weapon) {
        String text = weaponButtons().get(weapon).getText().trim();
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    /** @return a soma das munições das armas especiais (míssil grande, chuva e nuclear) */
    public int specialWeaponsTotal() {
        return weaponCount(WEAPON_BIG) + weaponCount(WEAPON_RAIN) + weaponCount(WEAPON_NUCLEAR);
    }

    private List<WebElement> weaponButtons() {
        wait.until(d -> d.findElements(WEAPON_BUTTONS).size() >= 4);
        return driver.findElements(WEAPON_BUTTONS);
    }

    // ------------------------------------------------------------------ presentes

    /**
     * @return a posição {@code [linha, coluna]} de um presente visível no tabuleiro do adversário,
     * ou {@code null} se não houver nenhum
     */
    public int[] findGift() {
        List<WebElement> gifts = driver.findElements(GIFT);
        if (gifts.isEmpty()) {
            return null;
        }
        WebElement td = gifts.get(0).findElement(By.xpath("ancestor::td[1]"));
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("cell-(\\d+)-(\\d+)").matcher(td.getAttribute("class"));
        if (!m.find()) {
            throw new NoSuchElementException("Presente sem coordenadas");
        }
        return new int[]{Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2))};
    }

    // ------------------------------------------------------------------ fim de jogo

    /** Desiste do jogo em curso (botão Resign/Abort game + confirmação). */
    public void resign() {
        wait.until(ExpectedConditions.elementToBeClickable(RESIGN_BUTTON)).click();
        wait.until(ExpectedConditions.elementToBeClickable(RESIGN_CONFIRM)).click();
    }

    /** @return {@code true} se o tabuleiro do adversário já não está no ecrã (o jogo terminou) */
    public boolean isGameScreenGone() {
        return driver.findElements(OPPONENT_BOARD).isEmpty();
    }
}
