package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US8</b>: o míssil grande atinge uma cruz de 5 casas.
 */
class UserStory8Test extends BaseBattleshipTest {

    private UserStory8 page;

    /** Abre o jogo e inicia uma partida contra o robot. */
    @BeforeEach
    void setUp() {
        page = new UserStory8(newDriver());
        page.open();
        page.startGameVsRobot(NICKNAME);
    }

    /** O jogador começa com 2 mísseis grandes; usar um marca 5 casas e gasta uma munição. */
    @Test
    @DisplayName("US8 - Míssil grande marca uma cruz de 5 casas")
    void bigMissileHitsCross() {
        assertEquals(2, page.weaponCount(BattleshipPage.WEAPON_BIG), "Deve começar com 2 mísseis grandes");

        page.fireBigMissileAt(5, 5);
        page.waitForCross(5, 5);

        assertTrue(page.isCrossMarked(5, 5), "As 5 casas da cruz devem ficar marcadas");
        assertEquals(1, page.weaponCount(BattleshipPage.WEAPON_BIG), "Deve sobrar 1 míssil grande");
    }
}
