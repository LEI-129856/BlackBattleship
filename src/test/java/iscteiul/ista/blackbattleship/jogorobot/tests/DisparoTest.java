package iscteiul.ista.blackbattleship.jogorobot.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.jogorobot.pages.DisparoPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US6: "Como jogador, quero disparar um míssil simples e
 * ver se acertei (fogo) ou falhei (água)."
 */
@Epic("Jogo contra o robot")
@Feature("Disparos")
@Story("US6 - Disparar míssil simples")
class DisparoTest extends BaseSelenideTest {

    private DisparoPage jogo;

    /** Começa um jogo e espera pela vez de atacar antes de cada teste. */
    @BeforeEach
    void comecarJogo() {
        jogo = page(DisparoPage.class);
        jogo.comecarJogoParaDisparar(novoNickname());
    }

    /** No início do jogo ainda nenhuma casa do adversário foi atingida. */
    @Test
    @DisplayName("US6 - No início nenhuma casa foi atingida")
    void inicioSemTiros() {
        jogo.casasAtingidas().shouldHave(size(0));
        assertFalse(jogo.casaAtingida(5, 5));
    }

    /** Depois de disparar, a casa mostra fogo ou água, mas não os dois. */
    @Test
    @DisplayName("US6 - O tiro mostra acerto ou falha")
    void tiroMostraResultado() {
        jogo.disparar(5, 5);

        assertTrue(jogo.casaAtingida(5, 5));
        assertNotEquals(jogo.acertou(5, 5), jogo.falhou(5, 5));
    }

    /** Cada tiro em casas diferentes fica marcado no tabuleiro. */
    @Test
    @DisplayName("US6 - Vários tiros ficam marcados no tabuleiro")
    void variosTirosMarcados() {
        jogo.disparar(0, 0);
        jogo.disparar(9, 9);
        jogo.disparar(3, 7);

        jogo.casasAtingidas().shouldHave(size(3));
    }
}
