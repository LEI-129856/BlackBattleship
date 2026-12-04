package iscteiul.ista.blackbattleship.torneiosrankings.tests;

import iscteiul.ista.blackbattleship.torneiosrankings.pages.BattleshipPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * US14: Como jogador, quero ver o leaderboard diário e o tempo que falta para acabar.
 */
@Epic("Torneios e rankings")
@Feature("US14 - Leaderboard diário")
@Owner("131834")
class UserStory14Test extends BaseTest {

    /**
     * O leaderboard diário tem jogadores e o contador do tempo que falta vai avançando.
     */
    @Test
    @Story("Ver o leaderboard diário")
    @DisplayName("UserStoryTest14 - leaderboard diário com jogadores e contador a avançar")
    @Description("Abre a página do jogo, confirma que há jogadores no leaderboard diário e que o contador muda.")
    void dailyLeaderboardShowsPlayersAndCountdown() {
        BattleshipPage page = open(BattleshipPage.URL, BattleshipPage.class);
        page.closeConsentBanner();

        assertTrue(page.dailyLeaderboardPlayers() > 0);

        String first = page.timeLeft();
        assertNotEquals(first, page.waitForNewTime(first));
    }
}
