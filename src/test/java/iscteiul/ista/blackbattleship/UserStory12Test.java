package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * US12: jogar online com um adversário aleatório.
 * <p>
 * Cenário UserStoryTest12 do ficheiro TestSuite_129881.side.
 * Usa apenas os métodos do Page Object {@link UserStory12}.
 * O teste não joga a partida: confirma apenas que o site encontra um adversário
 * e mostra o tabuleiro. O browser fecha no fim do teste (ver {@link BaseTest}).
 *
 * @author Rafael Passinhas (129881)
 */
class UserStory12Test extends BaseTest {

    /**
     * Clica em "Play online with a random player" e confirma que a partida começa:
     * o tabuleiro é apresentado e aparece o nome de um adversário.
     */
    @Test
    void onlineGameFindsRandomOpponent() {
        UserStory12 page = new UserStory12(driver);

        // Abri a página inicial do Battleship
        page.open();

        // Cliquei em "Play online with a random player"
        page.clickPlayOnline();

        // (se for pedido) escrevi e confirmei o nickname
        page.enterNicknameIfAsked("Tester129881");

        // Verifiquei que o tabuleiro do jogo é apresentado
        assertTrue(page.waitForBoard() > 0, "O tabuleiro do jogo devia ser apresentado");

        // Verifiquei que foi encontrado um adversário
        assertFalse(page.opponentNameText().isEmpty(), "Devia aparecer o nome do adversário");
    }
}