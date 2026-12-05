package iscteiul.ista.blackbattleship.paginainicialmultijogador.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página inicial da batalha naval: opções de jogo (US1), regras e perguntas
 * frequentes (US2) e pontos de entrada para jogar com um amigo (US11)
 * ou online com um adversário aleatório (US12).
 * <p>
 * Os localizadores vêm dos cenários gravados no Selenium IDE (TestSuite_129881.side).
 *
 * @author Rafael Passinhas (129881)
 */
// page_url = https://papergames.io/en/battleship
public class HomePage extends BasePage {

    /** Endereço da página do jogo em inglês. */
    public static final String URL = "https://papergames.io/en/battleship";

    // ---------- US1: opções de jogo ----------

    /** Botão "Play with a friend". */
    @FindBy(css = ".w-100:nth-child(1) .flex-grow-1")
    public SelenideElement playWithFriendButton;

    /** Botão "Play vs robot". */
    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    public SelenideElement playVsRobotButton;

    /** Botão "Create tournament". */
    @FindBy(css = ".position-relative > .front")
    public SelenideElement createTournamentButton;

    /** Botão "Play online with a random player". */
    @FindBy(css = ".btn-secondary:nth-child(2)")
    public SelenideElement playOnlineButton;

    // ---------- US2: regras e perguntas frequentes ----------

    /** Título da secção das regras. */
    @FindBy(xpath = "//h2[contains(.,'Rules of Battleship game online')]")
    public SelenideElement rulesTitle;

    /** Título da secção de perguntas frequentes. */
    @FindBy(xpath = "//h2[contains(.,'Frequently asked questions')]")
    public SelenideElement faqTitle;

    /** Pergunta "How many ships are in Battleship?". */
    @FindBy(xpath = "//h3[contains(.,'How many ships are in Battleship?')]")
    public SelenideElement shipsQuestion;

    /**
     * Faz scroll até um elemento, como um utilizador faria para o ler.
     *
     * @param element elemento a mostrar
     * @return o próprio elemento, já visível
     */
    @Step("Fazer scroll até ao elemento")
    public SelenideElement scrollTo(SelenideElement element) {
        pause();
        return element.scrollIntoView("{block: 'center'}").shouldBe(visible);
    }

    /**
     * Clica em "Play with a friend".
     *
     * @return a página de convite do amigo
     */
    @Step("Clicar em \"Play with a friend\"")
    public InviteFriendPage playWithFriend() {
        pause();
        playWithFriendButton.shouldBe(visible).click();
        return Selenide.page(InviteFriendPage.class);
    }

    /**
     * Clica em "Play online with a random player".
     *
     * @return a página da partida online
     */
    @Step("Clicar em \"Play online with a random player\"")
    public OnlineGamePage playOnline() {
        pause();
        playOnlineButton.shouldBe(visible).click();
        return Selenide.page(OnlineGamePage.class);
    }
}
