package iscteiul.ista.blackbattleship.jogorobot.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.jogorobot.pages.SalaDeJogoPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Testes de aceitação da US4: "Como jogador, quero jogar contra o robot para
 * treinar a qualquer hora."
 */
@Epic("Jogo contra o robot")
@Feature("Sala de jogo")
@Story("US4 - Jogar contra o robot")
class JogoContraRobotTest extends BaseSelenideTest {

    private SalaDeJogoPage sala;
    private String nickname;

    /** Começa um jogo contra o robot antes de cada teste. */
    @BeforeEach
    void comecarJogo() {
        nickname = novoNickname();
        sala = page(SalaDeJogoPage.class);
        sala.comecarJogoContraRobot(nickname);
    }

    /** O jogo abre numa sala própria (endereço com /r/). */
    @Test
    @DisplayName("US4 - O jogo contra o robot abre numa sala")
    void jogoAbreNumaSala() {
        webdriver().shouldHave(urlContaining("/r/"));
        sala.jogo().shouldBe(visible);
    }

    /** Na sala estão dois jogadores: o jogador e o robot. */
    @Test
    @DisplayName("US4 - Há um adversário robot na sala")
    void existeAdversarioRobot() {
        sala.nomesDosJogadores().shouldHave(size(2), Duration.ofSeconds(20));
        sala.nomesDosJogadores().get(0).shouldHave(exactText(nickname));
        sala.nomesDosJogadores().get(1).shouldNotHave(exactText(nickname))
                .shouldNotHave(exactText(""));
    }

    /** No início o jogador é convidado a atacar o robot. */
    @Test
    @DisplayName("US4 - O jogador é convidado a atacar")
    void jogadorConvidadoAAtacar() {
        sala.mensagemDeAtaque().should(exist, Duration.ofSeconds(30))
                .shouldHave(attributeMatching("textContent", "\\s*Attack your opponent!\\s*"),
                        Duration.ofSeconds(30));
    }
}
