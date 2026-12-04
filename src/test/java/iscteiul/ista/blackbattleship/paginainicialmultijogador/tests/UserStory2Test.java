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
import static com.codeborne.selenide.Selenide.open;

/**
 * US2: Como visitante, quero ler as regras e as perguntas frequentes
 * para perceber como se joga.
 *
 * @author Rafael Passinhas (129881)
 */
@Epic("Página inicial e multijogador")
@Feature("US2 - Regras e perguntas frequentes")
@Owner("129881")
class UserStory2Test extends BaseTest {

    /**
     * A página tem a secção das regras e a secção de perguntas frequentes.
     */
    @Test
    @Story("Ler as regras e as perguntas frequentes")
    @DisplayName("UserStoryTest2 - regras e perguntas frequentes apresentadas")
    @Description("Abre a página do jogo, faz scroll até às regras e às perguntas frequentes "
            + "e confirma a pergunta sobre o número de navios.")
    void rulesAndFaqAreShown() {
        HomePage page = open(HomePage.URL, HomePage.class);
        page.closeConsentBanner();

        page.scrollTo(page.rulesTitle).shouldHave(exactText("Rules of Battleship game online"));
        page.scrollTo(page.faqTitle).shouldHave(exactText("Frequently asked questions"));
        page.scrollTo(page.shipsQuestion).shouldHave(exactText("How many ships are in Battleship?"));
    }
}
