package iscteiul.ista.blackbattleship.jogorobot.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.jogorobot.pages.TabuleiroPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testes de aceitação da US5: "Como jogador, quero ver o meu tabuleiro 10x10 com a
 * frota colocada aleatoriamente para começar logo a jogar."
 */
@Epic("Jogo contra o robot")
@Feature("Tabuleiro")
@Story("US5 - Tabuleiro 10x10 com a frota")
class TabuleiroTest extends BaseSelenideTest {

    private TabuleiroPage tabuleiro;

    /** Começa um jogo contra o robot antes de cada teste. */
    @BeforeEach
    void comecarJogo() {
        tabuleiro = page(TabuleiroPage.class);
        tabuleiro.comecarJogo(novoNickname());
    }

    /** Aparecem os dois tabuleiros com os títulos certos. */
    @Test
    @DisplayName("US5 - Aparecem o meu tabuleiro e o do adversário")
    void doisTabuleirosVisiveis() {
        tabuleiro.tituloDoMeuTabuleiro().shouldHave(exactText("Your boats"));
        tabuleiro.tituloDoTabuleiroAdversario()
                .shouldHave(attributeMatching("textContent", ".*Your opponent's boats.*"));
    }

    /** Os dois tabuleiros têm 10x10 casas. */
    @Test
    @DisplayName("US5 - Os tabuleiros têm 10x10 casas")
    void tabuleirosDezPorDez() {
        tabuleiro.minhasCasas().shouldHave(size(100));
        tabuleiro.casasDoAdversario().shouldHave(size(100));
    }

    /** A frota tem 5 navios (5, 4, 3, 3 e 2 casas), ou seja 17 casas. */
    @Test
    @DisplayName("US5 - A frota tem 5 navios e 17 casas")
    void frotaColocada() {
        assertEquals(5, tabuleiro.numeroDeNavios());
        assertEquals(17, tabuleiro.casasComNavio());
    }
}
