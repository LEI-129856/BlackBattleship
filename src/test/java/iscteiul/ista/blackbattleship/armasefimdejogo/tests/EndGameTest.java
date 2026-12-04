package iscteiul.ista.blackbattleship.armasefimdejogo.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.armasefimdejogo.pages.EndGamePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US10</b>: o jogo termina e o jogador sai do ecrã de jogo.
 */
@Epic("Armas e fim do jogo")
@Feature("Fim do jogo")
@Story("US10 - Fim do jogo")
class EndGameTest extends BaseSelenideTest {

    private EndGamePage game;

    /** Abre o jogo e inicia uma partida contra o robot. */
    @BeforeEach
    void startGame() {
        game = page(EndGamePage.class);
        game.open();
        game.startGameVsRobot(NICKNAME);
    }

    /** Desistir termina o jogo: o tabuleiro desaparece e o site volta à página inicial. */
    @Test
    @DisplayName("US10 - O jogo termina quando o jogador desiste")
    void gameEndsWhenPlayerResigns() {
        game.playOneShotAndResign();
        game.waitForGameToEnd();

        assertTrue(game.isOutOfGameRoom(), "Depois de desistir o jogador devia sair da sala de jogo");
        assertTrue(game.isGameScreenGone(), "O tabuleiro do adversário devia desaparecer");
    }
}
