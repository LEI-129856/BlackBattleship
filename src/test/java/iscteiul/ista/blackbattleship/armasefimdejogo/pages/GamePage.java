package iscteiul.ista.blackbattleship.armasefimdejogo.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (com Page Factory do Selenide) do jogo Battleship em
 * <a href="https://papergames.io/en/battleship">papergames.io</a>.
 * <p>
 * Os elementos fixos da página são declarados com {@code @FindBy} e inicializados por
 * {@code Selenide.page(...)}. As casas do tabuleiro, que dependem de coordenadas, são
 * localizadas por {@link #cell(int, int)}. As classes das user stories estendem esta.
 */
public class GamePage {

    /** Endereço da página de entrada do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Índices dos botões de armas, pela ordem em que surgem no ecrã. */
    public static final int WEAPON_SIMPLE = 0;
    public static final int WEAPON_BIG = 1;
    public static final int WEAPON_RAIN = 2;
    public static final int WEAPON_NUCLEAR = 3;

    @FindBy(css = ".fc-cta-do-not-consent")
    protected SelenideElement cookiesDecline;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play vs robot')]")
    protected SelenideElement playVsRobot;

    @FindBy(css = "input[placeholder='Nickname']")
    protected SelenideElement nicknameInput;

    @FindBy(xpath = "//button[normalize-space()='Continue']")
    protected SelenideElement nicknameContinue;

    @FindBy(xpath = "//*[normalize-space(text())='Attack your opponent!']")
    protected SelenideElement myTurnBanner;

    @FindBy(css = ".opponent table.table-board")
    protected SelenideElement opponentBoard;

    @FindBy(css = ".weapon-button")
    protected ElementsCollection weaponButtons;

    @FindBy(css = ".opponent .gift")
    protected ElementsCollection gifts;

    @FindBy(xpath = "//button[normalize-space()='Resign' or normalize-space()='Abort game']")
    protected SelenideElement resignButton;

    @FindBy(css = "mat-dialog-container button.btn-danger")
    protected SelenideElement resignConfirm;

    // ------------------------------------------------------------------ entrada no jogo

    /** Abre a página inicial do jogo e recusa o aviso de cookies, se aparecer. */
    @Step("Abrir o jogo e recusar cookies")
    public void open() {
        Selenide.open(URL);
        try {
            cookiesDecline.shouldBe(visible, Duration.ofSeconds(6)).click();
        } catch (UIAssertionError ignored) {
            // o aviso de cookies nem sempre é mostrado
        }
    }

    /**
     * Inicia um jogo contra o robot. Se for pedido um nickname (primeira utilização), usa o indicado.
     *
     * @param nickname nickname a usar se o site o pedir
     */
    @Step("Iniciar jogo contra o robot (nickname {0})")
    public void startGameVsRobot(String nickname) {
        playVsRobot.shouldBe(visible).click();
        try {
            Selenide.Wait().withTimeout(Duration.ofSeconds(4))
                    .until(d -> nicknameInput.exists() || d.getCurrentUrl().contains("/r/"));
        } catch (TimeoutException ignored) {
            // segue para a verificação abaixo
        }
        if (nicknameInput.exists()) {
            nicknameInput.setValue(nickname);
            nicknameContinue.click();
            playVsRobot.shouldBe(visible).click();
        }
        webdriver().shouldHave(urlContaining("/r/"), Duration.ofSeconds(15));
        opponentBoard.shouldBe(visible, Duration.ofSeconds(15));
    }

    // ------------------------------------------------------------------ turnos e tiros

    /** Espera até ser a vez do jogador (aparece "Attack your opponent!"). */
    @Step("Esperar pela vez do jogador")
    public void waitForMyTurn() {
        myTurnBanner.shouldBe(visible, Duration.ofSeconds(30));
    }

    /** Devolve a casa (linha, coluna) do tabuleiro do adversário, com índices de 0 a 9. */
    public SelenideElement cell(int row, int col) {
        return $(".opponent td.cell-" + row + "-" + col);
    }

    /**
     * Dispara sobre a casa indicada com a arma atualmente selecionada.
     * <p>
     * O site ignora cliques dados durante animações ou quando um anúncio tapa o tabuleiro, por
     * isso o clique é repetido (alternando entre clique normal e clique via JavaScript) até a casa
     * ficar marcada ou se esgotarem as tentativas.
     */
    @Step("Disparar sobre a casa ({0}, {1})")
    public void fireAt(int row, int col) {
        for (int attempt = 0; attempt < 5; attempt++) {
            if (attempt % 2 == 0) {
                try {
                    cell(row, col).click();
                } catch (RuntimeException | AssertionError e) {
                    jsClick(row, col);
                }
            } else {
                jsClick(row, col);
            }
            try {
                Selenide.Wait().withTimeout(Duration.ofSeconds(3)).until(d -> isShot(row, col));
                return;
            } catch (TimeoutException ignored) {
                // tenta outra vez
            }
        }
    }

    /** Clique por JavaScript sobre o desenho da casa (contorna anúncios que tapam o tabuleiro). */
    protected void jsClick(int row, int col) {
        executeJavaScript(
                "var t=arguments[0].querySelector('svg')||arguments[0];"
                        + "t.dispatchEvent(new MouseEvent('click',{bubbles:true}))",
                cell(row, col).toWebElement());
    }

    /** @return {@code true} se a casa mostra uma falha (água) */
    public boolean isMiss(int row, int col) {
        return cell(row, col).$(".no-hit").exists();
    }

    /** @return {@code true} se a casa mostra um acerto (fogo ou caveira de navio afundado) */
    public boolean isHit(int row, int col) {
        return cell(row, col).$(".hit").exists();
    }

    /** @return {@code true} se a casa já foi atingida (acerto ou falha) */
    public boolean isShot(int row, int col) {
        return isHit(row, col) || isMiss(row, col);
    }

    /**
     * Espera até a casa ficar marcada e devolve se foi um acerto.
     * <p>
     * Logo a seguir ao clique a casa pode mostrar brevemente "falha" antes de o site confirmar o
     * acerto (fogo); por isso, depois de marcada, espera-se até 2 segundos pelo fogo.
     */
    public boolean waitForShotResult(int row, int col) {
        Selenide.Wait().withTimeout(Duration.ofSeconds(15)).until(d -> isShot(row, col));
        try {
            Selenide.Wait().withTimeout(Duration.ofSeconds(2)).until(d -> isHit(row, col));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ------------------------------------------------------------------ armas

    /** Seleciona a arma indicada (ver constantes {@code WEAPON_*}). */
    @Step("Selecionar a arma {0}")
    public void selectWeapon(int weapon) {
        weaponButton(weapon).click();
    }

    /** @return o botão da arma indicada */
    public SelenideElement weaponButton(int weapon) {
        weaponButtons.shouldHave(CollectionCondition.sizeGreaterThanOrEqual(4));
        return weaponButtons.get(weapon);
    }

    /** @return {@code true} se a arma indicada está selecionada */
    public boolean isWeaponSelected(int weapon) {
        return weaponButton(weapon).has(cssClass("is-selected"));
    }

    /** @return o número de munições da arma indicada (0 se não houver contador) */
    public int weaponCount(int weapon) {
        String text = weaponButton(weapon).text().trim();
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    /** @return a soma das munições das armas especiais (míssil grande, chuva e nuclear) */
    public int specialWeaponsTotal() {
        return weaponCount(WEAPON_BIG) + weaponCount(WEAPON_RAIN) + weaponCount(WEAPON_NUCLEAR);
    }

    // ------------------------------------------------------------------ presentes

    /**
     * @return a posição {@code [linha, coluna]} de um presente visível no tabuleiro do adversário,
     * ou {@code null} se não houver nenhum
     */
    public int[] findGift() {
        if (gifts.isEmpty()) {
            return null;
        }
        SelenideElement td = gifts.first().closest("td");
        Matcher m = Pattern.compile("cell-(\\d+)-(\\d+)").matcher(td.attr("class"));
        if (!m.find()) {
            throw new IllegalStateException("Presente sem coordenadas");
        }
        return new int[]{Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2))};
    }

    // ------------------------------------------------------------------ fim de jogo

    /** Desiste do jogo em curso (botão Resign/Abort game + confirmação). */
    @Step("Desistir do jogo")
    public void resign() {
        resignButton.shouldBe(visible).click();
        resignConfirm.shouldBe(visible).click();
    }

    /** @return {@code true} se o tabuleiro do adversário já não está no ecrã (o jogo terminou) */
    public boolean isGameScreenGone() {
        return !opponentBoard.exists();
    }
}
