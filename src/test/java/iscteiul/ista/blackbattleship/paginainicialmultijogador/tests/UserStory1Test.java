package iscteiul.ista.blackbattleship.paginainicialmultijogador.tests;

import iscteiul.ista.blackbattleship.paginainicialmultijogador.pages.HomePage;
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

/**
 * US1: Como visitante, quero ver na página inicial as opções de jogo
 * (amigo, robot, online, torneio) para escolher como jogar.
 *
 * @author Rafael Passinhas (129881)
 */
@Epic("Página inicial e multijogador")
@Feature("US1 - Opções de jogo")
@Owner("129881")
class UserStory1Test extends BaseTest {

    /**
     * A página inicial mostra as quatro opções de jogo.
     */
    @Test
    @Story("Ver as opções de jogo na página inicial")
    @DisplayName("UserStoryTest1 - página inicial mostra as quatro opções de jogo")
    @Description("Abre a página do jogo e confirma os botões Play with a friend, Play vs robot, "
            + "Create tournament e Play online with a random player.")
    void homePageShowsAllGameOptions() {
        HomePage page = open(HomePage.URL, HomePage.class);
        page.closeConsentBanner();

        page.playWithFriendButton.shouldHave(exactText("Play with a friend"));
        page.playVsRobotButton.shouldHave(exactText("Play vs robot"));
        page.createTournamentButton.shouldHave(exactText("Create tournament"));
        page.playOnlineButton.shouldHave(text("Play online with a random player"));
    }
}
