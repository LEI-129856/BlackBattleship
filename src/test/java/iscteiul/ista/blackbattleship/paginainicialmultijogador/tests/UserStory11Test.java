package iscteiul.ista.blackbattleship.paginainicialmultijogador.tests;

import iscteiul.ista.blackbattleship.paginainicialmultijogador.pages.HomePage;
import iscteiul.ista.blackbattleship.paginainicialmultijogador.pages.InviteFriendPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * US11: Como jogador, quero criar um link para jogar com um amigo sem precisar de conta.
 * O teste não partilha o link nem espera pelo amigo: só confirma que o link é criado.
 *
 * @author Rafael Passinhas (129881)
 */
@Epic("Página inicial e multijogador")
@Feature("US11 - Jogar com um amigo")
@Owner("129881")
class UserStory11Test extends BaseTest {

    /**
     * "Play with a friend" gera um link de convite sem ser preciso criar conta.
     */
    @Test
    @Story("Criar um link para jogar com um amigo")
    @DisplayName("UserStoryTest11 - link de convite criado sem conta")
    @Description("Clica em Play with a friend, indica um nickname de convidado e confirma "
            + "que aparece o link de convite e a mensagem para o partilhar.")
    void inviteLinkIsCreatedWithoutAccount() {
        HomePage home = open(HomePage.URL, HomePage.class);
        home.closeConsentBanner();

        InviteFriendPage invite = home.playWithFriend().withNickname("Tester129881");

        String link = invite.link();
        assertTrue(link.startsWith("https://papergames.io/en/r/"),
                "O link de convite devia começar por https://papergames.io/en/r/ mas era: " + link);
        invite.shareMessage.shouldHave(exactText("Share this link with a friend"));
    }
}
