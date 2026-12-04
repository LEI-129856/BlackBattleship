package iscteiul.ista.blackbattleship.armasefimdejogo.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.armasefimdejogo.pages.RepeatShotPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US7</b>: depois de acertar num navio, o jogador volta a disparar.
 */
@Epic("Armas e fim do jogo")
@Feature("Disparos")
@Story("US7 - Voltar a disparar depois de acertar")
class RepeatShotTest extends BaseSelenideTest {

    private RepeatShotPage game;

    /** Abre o jogo e inicia uma partida contra o robot. */
    @BeforeEach
    void startGame() {
        game = page(RepeatShotPage.class);
        game.open();
        game.startGameVsRobot(NICKNAME);
    }

    /** Após um acerto o tiro seguinte é aceite de imediato, sem esperar pelo robot. */
    @Test
    @DisplayName("US7 - Depois de acertar num navio o jogador dispara outra vez")
    void afterHitPlayerFiresAgain() {
        int[] hit = game.fireUntilFirstHit();
        game.cell(hit[0], hit[1]).$(".hit").should(exist);

        int[] next = game.fireAtFirstFreeCellQuickly();
        assertTrue(game.isShot(next[0], next[1]),
                "O tiro seguinte devia ser registado logo, porque acertar mantém a vez do jogador");
    }
}
