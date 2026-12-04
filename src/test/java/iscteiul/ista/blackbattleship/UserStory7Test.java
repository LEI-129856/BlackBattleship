package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US7</b>: depois de acertar num navio, o jogador volta a disparar.
 */
class UserStory7Test extends BaseBattleshipTest {

    private UserStory7 page;

    /** Abre o jogo e inicia uma partida contra o robot. */
    @BeforeEach
    void setUp() {
        page = new UserStory7(newDriver());
        page.open();
        page.startGameVsRobot(NICKNAME);
    }

    /** Após um acerto o tiro seguinte é aceite de imediato, sem esperar pelo robot. */
    @Test
    @DisplayName("US7 - Depois de acertar num navio o jogador dispara outra vez")
    void afterHitPlayerFiresAgain() {
        int[] hit = page.fireUntilFirstHit();
        assertTrue(page.isHit(hit[0], hit[1]), "O primeiro tiro certeiro devia mostrar fogo");

        int[] next = page.fireAtFirstFreeCellQuickly();
        assertTrue(page.isShot(next[0], next[1]),
                "O tiro seguinte devia ser registado logo, porque acertar mantém a vez do jogador");
    }
}
