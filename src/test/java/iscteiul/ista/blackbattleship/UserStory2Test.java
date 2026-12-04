package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * US2: ler as regras e as perguntas frequentes para perceber como se joga.
 * <p>
 * Cenário UserStoryTest2 do ficheiro TestSuite_129881.side.
 * Usa apenas os métodos do Page Object {@link UserStory2}.
 *
 * @author Rafael Passinhas (129881)
 */
class UserStory2Test extends BaseTest {

    /**
     * Abre a página inicial e confirma que existem a secção das regras,
     * a secção de perguntas frequentes e a pergunta sobre o número de navios.
     */
    @Test
    void rulesAndFaqAreShown() {
        UserStory2 page = new UserStory2(driver);

        // Abri a página inicial do Battleship
        page.open();

        // Verifiquei a secção das regras do jogo
        assertEquals("Rules of Battleship game online", page.rulesTitleText());

        // Verifiquei a secção de perguntas frequentes
        assertEquals("Frequently asked questions", page.faqTitleText());

        // Verifiquei a pergunta sobre o número de navios
        assertEquals("How many ships are in Battleship?", page.shipsQuestionText());
    }
}