package iscteiul.ista.blackbattleship.armasefimdejogo.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.armasefimdejogo.pages.BigMissilePage;
import iscteiul.ista.blackbattleship.armasefimdejogo.pages.GamePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US8</b>: o míssil grande atinge uma cruz de 5 casas.
 */
@Epic("Armas e fim do jogo")
@Feature("Armas")
@Story("US8 - Míssil grande")
class BigMissileTest extends BaseSelenideTest {

    private BigMissilePage game;

    /** Abre o jogo e inicia uma partida contra o robot. */
    @BeforeEach
    void startGame() {
        game = page(BigMissilePage.class);
        game.open();
        game.startGameVsRobot(NICKNAME);
    }

    /** O jogador começa com 2 mísseis grandes; usar um marca 5 casas e gasta uma munição. */
    @Test
    @DisplayName("US8 - Míssil grande marca uma cruz de 5 casas")
    void bigMissileHitsCross() {
        assertEquals(2, game.weaponCount(GamePage.WEAPON_BIG), "Deve começar com 2 mísseis grandes");

        game.fireBigMissileAt(5, 5);
        game.waitForCross(5, 5);

        assertTrue(game.isCrossMarked(5, 5), "As 5 casas da cruz devem ficar marcadas");
        assertEquals(1, game.weaponCount(GamePage.WEAPON_BIG), "Deve sobrar 1 míssil grande");
    }
}
