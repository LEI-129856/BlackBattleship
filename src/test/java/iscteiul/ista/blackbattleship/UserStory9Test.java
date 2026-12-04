package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US9</b>: apanhar um presente dá armas extra.
 * <p>
 * Os presentes aparecem aleatoriamente; se nenhum surgir durante a partida o teste é ignorado
 * (e não falha), porque não é possível provocar a sua aparição.
 */
class UserStory9Test extends BaseBattleshipTest {

    private UserStory9 page;

    /** Abre o jogo e inicia uma partida contra o robot. */
    @BeforeEach
    void setUp() {
        page = new UserStory9(newDriver());
        page.open();
        page.startGameVsRobot(NICKNAME);
    }

    /** Ao acertar na casa de um presente, o total de armas especiais aumenta. */
    @Test
    @DisplayName("US9 - Apanhar um presente dá armas extra")
    void pickingUpGiftGivesWeapon() {
        int[] gift = page.playUntilGiftAppears();
        Assumptions.assumeTrue(gift != null, "Nenhum presente apareceu nesta partida");

        int before = page.specialWeaponsTotal();
        page.pickUpGift(gift);

        assertTrue(page.specialWeaponsTotal() > before,
                "O total de armas especiais devia aumentar depois de apanhar o presente");
    }
}
