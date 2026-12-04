package iscteiul.ista.blackbattleship.torneiosrankings.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.visible;

/**
 * Página principal da batalha naval: leaderboard diário (US14),
 * ranking dos últimos 30 dias (US15), definições e login (US16).
 */
// page_url = https://papergames.io/en/battleship
public class BattleshipPage extends BasePage {

    /** Endereço da página do jogo em inglês. */
    public static final String URL = "https://papergames.io/en/battleship";

    private static final Pattern COUNTDOWN =
            Pattern.compile("Daily leaderboard, ends in\\s+(\\d{1,2}:\\d{2}:\\d{2})");

    /** Linhas do leaderboard diário. */
    @FindBy(css = "app-tournament-leaderboard tr")
    public ElementsCollection dailyLeaderboardRows;

    /** Área do ranking geral dos últimos 30 dias. */
    @FindBy(css = ".area-ranka")
    public SelenideElement rankingArea;

    /** Título da última coluna do ranking (pontuação). */
    @FindBy(css = "app-ranka-leaderboard th:last-child")
    public SelenideElement rankingScoreHeader;

    /** Linhas de jogadores do ranking. */
    @FindBy(xpath = "//app-ranka-leaderboard//tr[td]")
    public ElementsCollection rankingPlayerRows;

    /** Botão "Login". */
    @FindBy(xpath = "//button[normalize-space()='Login']")
    public SelenideElement loginButton;

    /** Botão das definições, ao lado do botão "Login". */
    @FindBy(xpath = "//button[normalize-space()='Login']"
            + "/ancestor::*[.//button[contains(@class,'mat-mdc-icon-button')]][1]"
            + "//button[contains(@class,'mat-mdc-icon-button')]")
    public SelenideElement settingsButton;

    /**
     * Espera que o leaderboard diário tenha jogadores.
     *
     * @return número de linhas do leaderboard diário
     */
    @Step("Consultar os jogadores do leaderboard diário")
    public int dailyLeaderboardPlayers() {
        return dailyLeaderboardRows.shouldHave(sizeGreaterThan(0)).size();
    }

    /**
     * Lê o contador do leaderboard diário.
     *
     * @return o tempo que falta para o leaderboard acabar (hh:mm:ss)
     */
    @Step("Consultar o tempo que falta para o leaderboard diário acabar")
    public String timeLeft() {
        return Selenide.Wait().until(d -> {
            Matcher m = COUNTDOWN.matcher(d.findElement(By.tagName("body")).getText());
            return m.find() ? m.group(1) : null;
        });
    }

    /**
     * Espera que o contador avance em relação a um valor lido antes.
     *
     * @param previous valor lido anteriormente
     * @return o novo valor do contador
     */
    @Step("Esperar que o contador avance a partir de {previous}")
    public String waitForNewTime(String previous) {
        return Selenide.Wait().until(d -> {
            String now = timeLeft();
            return now.equals(previous) ? null : now;
        });
    }

    /**
     * Espera que o ranking geral carregue.
     *
     * @return número de jogadores no ranking
     */
    @Step("Consultar os jogadores do ranking dos últimos 30 dias")
    public int rankingPlayers() {
        return rankingPlayerRows.shouldHave(sizeGreaterThan(0)).size();
    }

    /**
     * Abre a janela das definições.
     *
     * @return a janela das definições
     */
    @Step("Abrir as definições")
    public SettingsDialog openSettings() {
        pause();
        settingsButton.shouldBe(visible).click();
        return Selenide.page(SettingsDialog.class);
    }

    /**
     * Abre a janela de login.
     *
     * @return a janela de login
     */
    @Step("Abrir a janela de login")
    public LoginDialog openLogin() {
        pause();
        loginButton.shouldBe(visible).click();
        return Selenide.page(LoginDialog.class);
    }
}
