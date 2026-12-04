package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US10</b>: o jogo termina e o jogador sai do ecrã de jogo.
 */
class UserStory10Test extends BaseBattleshipTest {

    private UserStory10 page;

    /** Abre o jogo e inicia uma partida contra o robot. */
    @BeforeEach
    void setUp() {
        page = new UserStory10(newDriver());
        page.open();
        page.startGameVsRobot(NICKNAME);
    }

    /** Desistir termina o jogo: o tabuleiro desaparece e o site volta à página inicial. */
    @Test
    @DisplayName("US10 - O jogo termina quando o jogador desiste")
    void gameEndsWhenPlayerResigns() {
        page.playOneShotAndResign();
        page.waitForGameToEnd();

        assertTrue(page.isOutOfGameRoom(), "Depois de desistir o jogador devia sair da sala de jogo");
        assertTrue(page.isGameScreenGone(), "O tabuleiro do adversário devia desaparecer");
    }
}
