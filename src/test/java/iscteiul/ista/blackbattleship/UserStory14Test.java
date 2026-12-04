package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * US14: ver o leaderboard diário e o tempo que falta para acabar.
 */
class UserStory14Test extends BaseTest {

    @Test
    void dailyLeaderboardShowsPlayersAndCountdown() {
        UserStory14 page = new UserStory14(driver);
        page.open();

        assertTrue(page.players() > 0);

        String first = page.timeLeft();
        assertNotEquals(first, page.waitForNewTime(first));
    }
}
