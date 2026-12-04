package iscteiul.ista.blackbattleship.jogorobot.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.jogorobot.pages.NicknamePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/**
 * Testes de aceitação da US3: "Como jogador, quero definir um nickname para ser
 * identificado no jogo."
 */
@Epic("Jogo contra o robot")
@Feature("Nickname")
@Story("US3 - Definir nickname")
class NicknameTest extends BaseSelenideTest {

    private NicknamePage pagina;

    /** Abre a página do jogo antes de cada teste. */
    @BeforeEach
    void abrirPagina() {
        pagina = page(NicknamePage.class);
        pagina.abrir();
    }

    /** Ao escolher jogar, aparece a janela para escrever o nickname. */
    @Test
    @DisplayName("US3 - Aparece a janela para escolher o nickname")
    void apareceJanelaNickname() {
        pagina.jogarContraRobot();

        pagina.campoNickname().shouldBe(visible);
    }

    /** Um nickname com menos de 3 caracteres não é aceite. */
    @Test
    @DisplayName("US3 - Nickname demasiado curto não é aceite")
    void nicknameCurtoInvalido() {
        pagina.jogarContraRobot();
        pagina.escreverNickname("ab");

        pagina.formularioNickname().shouldHave(cssClass("ng-invalid"));
    }

    /** O nickname escolhido aparece no topo do jogo. */
    @Test
    @DisplayName("US3 - O nickname escolhido aparece no jogo")
    void nicknameApareceNoJogo() {
        String nickname = novoNickname();

        pagina.jogarContraRobot();
        pagina.escreverNickname(nickname);
        pagina.confirmarNickname();

        pagina.nomesDosJogadores().shouldHave(sizeGreaterThanOrEqual(1), Duration.ofSeconds(20));
        pagina.nomesDosJogadores().first().shouldHave(exactText(nickname));
    }
}
