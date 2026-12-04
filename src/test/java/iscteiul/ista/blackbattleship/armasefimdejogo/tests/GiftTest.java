package iscteiul.ista.blackbattleship.armasefimdejogo.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.armasefimdejogo.pages.GiftPage;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US9</b>: apanhar um presente dá armas extra.
 * <p>
 * Os presentes aparecem aleatoriamente; se nenhum surgir durante a partida o teste é ignorado
 * (e não falha), porque não é possível provocar a sua aparição.
 */
@Epic("Armas e fim do jogo")
@Feature("Armas")
@Story("US9 - Presentes")
class GiftTest extends BaseSelenideTest {

    private GiftPage game;

    /** Abre o jogo e inicia uma partida contra o robot. */
    @BeforeEach
    void startGame() {
        game = page(GiftPage.class);
        game.open();
        game.startGameVsRobot(NICKNAME);
    }

    /** Ao acertar na casa de um presente, o total de armas especiais aumenta. */
    @Test
    @DisplayName("US9 - Apanhar um presente dá armas extra")
    void pickingUpGiftGivesWeapon() {
        int[] gift = game.playUntilGiftAppears();
        Assumptions.assumeTrue(gift != null, "Nenhum presente apareceu nesta partida");

        int before = game.specialWeaponsTotal();
        game.pickUpGift(gift);

        assertTrue(game.specialWeaponsTotal() > before,
                "O total de armas especiais devia aumentar depois de apanhar o presente");
    }
}
