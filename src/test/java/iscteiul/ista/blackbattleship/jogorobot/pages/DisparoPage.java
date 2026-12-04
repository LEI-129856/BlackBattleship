package iscteiul.ista.blackbattleship.jogorobot.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object da user story US6 - Disparar um míssil simples.
 * <p>
 * Representa o tabuleiro do adversário, onde o jogador dispara. Um acerto aparece
 * como fogo (elemento com a classe "hit") e uma falha como água (svg "no-hit").
 */
public class DisparoPage extends TabuleiroPage {

    @FindBy(css = "app-battleship .opponent table.table-board td .hit, "
            + "app-battleship .opponent table.table-board td svg.no-hit")
    protected ElementsCollection casasAtingidas;

    /**
     * Começa um jogo contra o robot e espera pela vez de atacar.
     *
     * @param nickname o nickname do jogador
     */
    @Step("Começar o jogo e esperar pela vez de atacar")
    public void comecarJogoParaDisparar(String nickname) {
        comecarJogo(nickname);
        mensagemDeAtaque.should(exist, Duration.ofSeconds(30))
                .shouldHave(attributeMatching("textContent", ".*Attack your opponent!.*"),
                        Duration.ofSeconds(30));
    }

    /**
     * @param linha  linha da casa (0 a 9)
     * @param coluna coluna da casa (0 a 9)
     * @return a casa do tabuleiro do adversário
     */
    public SelenideElement casa(int linha, int coluna) {
        return $("app-battleship .opponent table.table-board td.cell-" + linha + "-" + coluna);
    }

    /**
     * Dispara um míssil simples sobre uma casa do adversário e espera pelo resultado.
     * Se ainda for a vez do robot, volta a clicar até o tiro ficar marcado.
     *
     * @param linha  linha da casa (0 a 9)
     * @param coluna coluna da casa (0 a 9)
     */
    @Step("Disparar sobre a casa ({0}, {1})")
    public void disparar(int linha, int coluna) {
        try {
            Selenide.Wait().withTimeout(Duration.ofSeconds(30)).until(d -> {
                if (!casaAtingida(linha, coluna)) {
                    casa(linha, coluna).click();
                }
                Selenide.sleep(700);
                return casaAtingida(linha, coluna);
            });
        } catch (TimeoutException e) {
            throw new AssertionError("Sem resultado na casa " + linha + "-" + coluna, e);
        }
    }

    /** @return true se a casa já mostra fogo ou água */
    public boolean casaAtingida(int linha, int coluna) {
        return acertou(linha, coluna) || falhou(linha, coluna);
    }

    /** @return true se o tiro na casa acertou num navio (fogo) */
    public boolean acertou(int linha, int coluna) {
        return casa(linha, coluna).$(".hit").exists();
    }

    /** @return true se o tiro na casa caiu na água */
    public boolean falhou(int linha, int coluna) {
        return casa(linha, coluna).$("svg.no-hit").exists();
    }

    /** @return as casas do adversário já atingidas (acertos e falhas) */
    public ElementsCollection casasAtingidas() {
        return casasAtingidas;
    }
}
