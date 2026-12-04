package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * US15: ver o ranking geral dos últimos 30 dias.
 */
class UserStory15Test extends BaseTest {

    /**
     * Confirma o título do ranking, a coluna "Score" e que há jogadores na tabela.
     */
    @Test
    void generalRankingShowsScoresOfTheLast30Days() {
        UserStory15 page = new UserStory15(driver);
        page.open();

        assertTrue(page.rankingText().contains("General ranking since 30 days"));
        assertEquals("Score", page.scoreColumnTitle());
        assertTrue(page.players() > 0);
    }
}
