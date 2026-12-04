package iscteiul.ista.blackbattleship.paginainicialmultijogador.tests;

import iscteiul.ista.blackbattleship.paginainicialmultijogador.pages.HomePage;
import iscteiul.ista.blackbattleship.paginainicialmultijogador.pages.OnlineGamePage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * US12: Como jogador, quero jogar online com um adversário aleatório.
 * O teste não joga a partida: confirma apenas que é encontrado um adversário
 * e que o tabuleiro aparece. O browser fecha no fim do teste.
 *
 * @author Rafael Passinhas (129881)
 */
@Epic("Página inicial e multijogador")
@Feature("US12 - Jogar online")
@Owner("129881")
class UserStory12Test extends BaseTest {

    /**
     * "Play online with a random player" encontra um adversário e começa a partida.
     */
    @Test
    @Story("Jogar online com um adversário aleatório")
    @DisplayName("UserStoryTest12 - partida online encontra um adversário")
    @Description("Clica em Play online with a random player e confirma que aparece "
            + "o tabuleiro da partida e o nome de um adversário.")
    void onlineGameFindsRandomOpponent() {
        HomePage home = open(HomePage.URL, HomePage.class);
        home.closeConsentBanner();

        OnlineGamePage game = home.playOnline().withNickname("Tester129881");

        assertTrue(game.waitForBoard() > 0, "O tabuleiro da partida devia ser apresentado");
        assertFalse(game.opponent().isEmpty(), "Devia aparecer o nome do adversário");
    }
}
