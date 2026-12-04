package iscteiul.ista.blackbattleship.jogorobot.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Page Object da user story US5 - Tabuleiro 10x10 com a frota.
 * <p>
 * Representa os dois tabuleiros do jogo: o do jogador, com os navios colocados
 * ao acaso, e o do adversário. Numa casa com navio a classe do td inclui o
 * identificador do navio (duas letras); uma casa vazia tem "undefined".
 */
public class TabuleiroPage extends SalaDeJogoPage {

    @FindBy(css = "app-battleship .current-player .header")
    protected SelenideElement tituloDoMeuTabuleiro;

    @FindBy(css = "app-battleship .opponent .header")
    protected SelenideElement tituloDoTabuleiroAdversario;

    @FindBy(css = "app-battleship .current-player table.table-board td")
    protected ElementsCollection minhasCasas;

    @FindBy(css = "app-battleship .opponent table.table-board td")
    protected ElementsCollection casasDoAdversario;

    /**
     * Começa um jogo contra o robot e espera que os dois tabuleiros apareçam.
     *
     * @param nickname o nickname do jogador
     */
    @Step("Começar o jogo e esperar pelos dois tabuleiros")
    public void comecarJogo(String nickname) {
        comecarJogoContraRobot(nickname);
        $$("app-battleship table.table-board").shouldHave(size(2), Duration.ofSeconds(20));
    }

    /** @return o título do tabuleiro do jogador */
    public SelenideElement tituloDoMeuTabuleiro() {
        return tituloDoMeuTabuleiro;
    }

    /** @return o título do tabuleiro do adversário (pisca, por isso lê-se o textContent) */
    public SelenideElement tituloDoTabuleiroAdversario() {
        return tituloDoTabuleiroAdversario;
    }

    /** @return as casas do tabuleiro do jogador */
    public ElementsCollection minhasCasas() {
        return minhasCasas;
    }

    /** @return as casas do tabuleiro do adversário */
    public ElementsCollection casasDoAdversario() {
        return casasDoAdversario;
    }

    /** @return o número de casas do jogador ocupadas por navios */
    @Step("Contar as casas com navio")
    public int casasComNavio() {
        return (int) identificadoresDosNavios().stream().filter(id -> !id.isEmpty()).count();
    }

    /** @return o número de navios diferentes no tabuleiro do jogador */
    @Step("Contar os navios")
    public int numeroDeNavios() {
        Set<String> navios = identificadoresDosNavios().stream()
                .filter(id -> !id.isEmpty())
                .collect(Collectors.toSet());
        return navios.size();
    }

    private List<String> identificadoresDosNavios() {
        return minhasCasas.attributes("class").stream()
                .map(TabuleiroPage::identificadorDoNavio)
                .toList();
    }

    private static String identificadorDoNavio(String classe) {
        String id = classe
                .replaceAll("cell-\\d+-\\d+", "")
                .replace("ng-star-inserted", "")
                .trim();
        return id.equals("undefined") || id.equals("null") ? "" : id;
    }
}
