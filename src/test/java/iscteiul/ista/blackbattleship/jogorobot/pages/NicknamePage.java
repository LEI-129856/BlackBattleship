package iscteiul.ista.blackbattleship.jogorobot.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object da user story US3 - Definir um nickname.
 * <p>
 * Representa a página inicial do Battleship em papergames.io e a janela onde o
 * jogador escreve o nickname. Os elementos são inicializados pela Page Factory
 * do Selenide ({@code Selenide.page(NicknamePage.class)}).
 */
public class NicknamePage {

    /** Endereço da página do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".fc-cta-do-not-consent")
    protected SelenideElement recusarCookiesButton;

    @FindBy(xpath = "//main//button[contains(., 'Play vs robot')]")
    protected SelenideElement jogarContraRobotButton;

    @FindBy(css = "mat-dialog-container input[formcontrolname='username']")
    protected SelenideElement nicknameInput;

    @FindBy(css = "mat-dialog-container form")
    protected SelenideElement nicknameForm;

    @FindBy(css = "mat-dialog-container button[type='submit']")
    protected SelenideElement continuarButton;

    @FindBy(css = "app-room-players .text-truncate")
    protected ElementsCollection nomesDosJogadores;

    /** Abre a página do jogo e recusa os cookies, se o aviso aparecer. */
    @Step("Abrir o Battleship e recusar cookies")
    public void abrir() {
        Selenide.open(URL);
        try {
            recusarCookiesButton.shouldBe(visible, Duration.ofSeconds(6)).click();
        } catch (UIAssertionError e) {
            // o aviso de cookies nem sempre aparece
        }
    }

    /** Carrega no botão "Play vs robot". */
    @Step("Carregar em Play vs robot")
    public void jogarContraRobot() {
        jogarContraRobotButton.shouldBe(visible).click();
    }

    /**
     * Escreve o nickname na janela.
     *
     * @param nickname o nickname a usar
     */
    @Step("Escrever o nickname {0}")
    public void escreverNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
    }

    /** Confirma o nickname escrito. */
    @Step("Confirmar o nickname")
    public void confirmarNickname() {
        continuarButton.shouldBe(visible).click();
    }

    /** @return o campo onde se escreve o nickname */
    public SelenideElement campoNickname() {
        return nicknameInput;
    }

    /** @return o formulário do nickname (tem a classe ng-valid quando o nickname é aceite) */
    public SelenideElement formularioNickname() {
        return nicknameForm;
    }

    /** @return os nomes dos jogadores mostrados no topo da sala de jogo */
    public ElementsCollection nomesDosJogadores() {
        return nomesDosJogadores;
    }
}
