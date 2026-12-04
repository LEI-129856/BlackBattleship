package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da <b>US10</b>: «Como jogador, quero ver quando o jogo acaba e quem ganhou.»
 * <p>
 * Um jogo completo contra o robot demora vários minutos e o resultado (vitória/derrota) não é
 * controlável, por isso o cenário automatizado termina o jogo de forma determinística
 * desistindo (Resign) e verifica que o jogo deixa de estar em curso.
 */
public class UserStory10 extends BattleshipPage {

    /** @param driver o WebDriver já iniciado */
    public UserStory10(WebDriver driver) {
        super(driver);
    }

    /** Joga um tiro e desiste do jogo, confirmando a desistência. */
    public void playOneShotAndResign() {
        waitForMyTurn();
        fireAt(5, 5);
        waitForShotResult(5, 5);
        resign();
    }

    /** Espera que o jogo termine e o site saia do ecrã de jogo (volta à página inicial). */
    public void waitForGameToEnd() {
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/r/")));
    }

    /** @return {@code true} se o URL atual já não é o de uma sala de jogo */
    public boolean isOutOfGameRoom() {
        return !driver.getCurrentUrl().contains("/r/");
    }
}
