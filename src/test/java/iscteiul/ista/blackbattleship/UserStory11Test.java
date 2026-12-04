package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * US11: criar um link para jogar com um amigo sem precisar de conta.
 * <p>
 * Cenário UserStoryTest11 do ficheiro TestSuite_129881.side.
 * Usa apenas os métodos do Page Object {@link UserStory11}.
 * O teste não partilha o link nem espera pelo amigo: só confirma que o link é criado.
 *
 * @author Rafael Passinhas (129881)
 */
class UserStory11Test extends BaseTest {

    /**
     * Clica em "Play with a friend", indica um nickname (sem criar conta)
     * e confirma que aparece o link de convite e a mensagem para o partilhar.
     */
    @Test
    void inviteLinkIsCreatedWithoutAccount() {
        UserStory11 page = new UserStory11(driver);

        // Abri a página inicial do Battleship
        page.open();

        // Cliquei em "Play with a friend"
        page.clickPlayWithFriend();

        // Escrevi o nickname e confirmei o nickname
        page.enterNicknameIfAsked("Tester129881");

        // Verifiquei que o link de convite é apresentado
        String link = page.inviteLinkText();
        assertTrue(link.startsWith("https://papergames.io/en/r/"),
                "O link de convite devia começar por https://papergames.io/en/r/ mas era: " + link);

        // Verifiquei a mensagem "Share this link with a friend"
        assertEquals("Share this link with a friend", page.shareMessageText());
    }
}