package iscteiul.ista.blackbattleship.armasefimdejogo.pages;

import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Página da <b>US10</b>: «Como jogador, quero ver quando o jogo acaba e quem ganhou.»
 * <p>
 * Um jogo completo contra o robot demora vários minutos e o resultado não é controlável, por
 * isso o cenário termina o jogo de forma determinística desistindo (Resign).
 */
public class EndGamePage extends GamePage {

    /** Joga um tiro e desiste do jogo, confirmando a desistência. */
    @Step("Jogar um tiro e desistir")
    public void playOneShotAndResign() {
        waitForMyTurn();
        fireAt(5, 5);
        waitForShotResult(5, 5);
        resign();
    }

    /** Espera que o jogo termine e o site saia do ecrã de jogo (volta à página inicial). */
    @Step("Esperar pelo fim do jogo")
    public void waitForGameToEnd() {
        webdriver().shouldNotHave(urlContaining("/r/"), Duration.ofSeconds(15));
    }

    /** @return {@code true} se o URL atual já não é o de uma sala de jogo */
    public boolean isOutOfGameRoom() {
        return !url().contains("/r/");
    }
}
