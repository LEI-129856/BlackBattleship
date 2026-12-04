package iscteiul.ista.blackbattleship.paginainicialmultijogador.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.visible;

/**
 * Partida online com um adversário aleatório (US12).
 * A procura de adversário pode demorar, por isso as esperas são mais longas.
 *
 * @author Rafael Passinhas (129881)
 */
public class OnlineGamePage extends BasePage {

    /** Tempo máximo para o site encontrar um adversário. */
    private static final Duration MATCHMAKING_TIMEOUT = Duration.ofSeconds(60);

    /** Casas do tabuleiro de jogo. */
    @FindBy(css = ".intersection")
    public ElementsCollection boardCells;

    /** Nome do adversário, mostrado no topo da partida. */
    @FindBy(css = ".text-end > .text-truncate")
    public SelenideElement opponentName;

    /**
     * Escolhe o nickname, caso o site o peça.
     *
     * @param nickname nickname do jogador convidado
     * @return esta página
     */
    @Step("Indicar o nickname, se for pedido")
    public OnlineGamePage withNickname(String nickname) {
        Selenide.page(NicknameDialog.class).enterNicknameIfAsked(nickname);
        return this;
    }

    /**
     * Espera que o site encontre um adversário e mostre o tabuleiro.
     *
     * @return o número de casas do tabuleiro
     */
    @Step("Esperar pelo tabuleiro da partida")
    public int waitForBoard() {
        return boardCells.shouldHave(sizeGreaterThan(0), MATCHMAKING_TIMEOUT).size();
    }

    /**
     * Lê o nome do adversário encontrado.
     *
     * @return o nome do adversário
     */
    @Step("Ler o nome do adversário")
    public String opponent() {
        pause();
        return opponentName.shouldBe(visible, MATCHMAKING_TIMEOUT).getText().trim();
    }
}
