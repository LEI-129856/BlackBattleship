package iscteiul.ista.blackbattleship.torneiosrankings.tests;

import iscteiul.ista.blackbattleship.torneiosrankings.pages.BattleshipPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * US15: Como jogador, quero ver o ranking geral dos últimos 30 dias.
 */
@Epic("Torneios e rankings")
@Feature("US15 - Ranking dos últimos 30 dias")
@Owner("131834")
class UserStory15Test extends BaseTest {

    /**
     * O ranking geral tem título, a coluna "Score" e jogadores.
     */
    @Test
    @Story("Ver o ranking geral")
    @DisplayName("UserStoryTest15 - ranking dos últimos 30 dias com pontuações")
    @Description("Abre a página do jogo e confirma o título do ranking, a coluna Score e que há jogadores.")
    void generalRankingShowsScoresOfTheLast30Days() {
        BattleshipPage page = open(BattleshipPage.URL, BattleshipPage.class);
        page.closeConsentBanner();

        assertTrue(page.rankingPlayers() > 0);
        page.rankingArea.shouldHave(text("General ranking since 30 days"));
        page.rankingScoreHeader.shouldHave(exactText("Score"));
    }
}
