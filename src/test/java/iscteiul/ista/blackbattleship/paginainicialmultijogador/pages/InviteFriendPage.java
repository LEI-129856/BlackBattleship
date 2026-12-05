package iscteiul.ista.blackbattleship.paginainicialmultijogador.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Ecrã do convite para jogar com um amigo (US11): mostra o link a partilhar.
 *
 * @author Rafael Passinhas (129881)
 */
public class InviteFriendPage extends BasePage {

    /** Link de convite gerado para o amigo. */
    @FindBy(css = ".copy-text > span")
    public SelenideElement inviteLink;

    /** Mensagem "Share this link with a friend". */
    @FindBy(css = ".display-6")
    public SelenideElement shareMessage;

    /**
     * Escolhe o nickname, caso o site o peça.
     *
     * @param nickname nickname do jogador convidado
     * @return esta página
     */
    @Step("Indicar o nickname, se for pedido")
    public InviteFriendPage withNickname(String nickname) {
        Selenide.page(NicknameDialog.class).enterNicknameIfAsked(nickname);
        return this;
    }

    /**
     * Lê o link de convite apresentado.
     *
     * @return o link de convite
     */
    @Step("Ler o link de convite")
    public String link() {
        pause();
        return inviteLink.shouldBe(visible).getText().trim();
    }
}
