package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * US1: ver na página inicial as opções de jogo (amigo, robot, online, torneio).
 * <p>
 * Cenário UserStoryTest1 do ficheiro TestSuite_129881.side.
 * Usa apenas os métodos do Page Object {@link UserStory1}.
 *
 * @author Rafael Passinhas (129881)
 */
class UserStory1Test extends BaseTest {

    /**
     * Abre a página inicial e confirma que aparecem as quatro opções de jogo:
     * jogar com um amigo, contra o robot, criar torneio e jogar online.
     */
    @Test
    void homePageShowsAllGameOptions() {
        UserStory1 page = new UserStory1(driver);

        // Abri a página inicial do Battleship
        page.open();

        // Verifiquei a opção "Play with a friend"
        assertEquals("Play with a friend", page.playWithFriendText());

        // Verifiquei a opção "Play vs robot"
        assertEquals("Play vs robot", page.playVsRobotText());

        // Verifiquei a opção "Create tournament"
        assertEquals("Create tournament", page.createTournamentText());

        // Verifiquei a opção "Play online with a random player"
        assertEquals("Play online with a random player", page.playOnlineText());
    }
}