package iscteiul.ista.blackbattleship.paginainicialmultijogador.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Janela de registo como convidado, onde se escolhe um nickname sem criar conta.
 * Aparece antes de jogar, apenas se o browser ainda não tiver um nickname guardado.
 *
 * @author Rafael Passinhas (129881)
 */
public class NicknameDialog extends BasePage {

    /** Campo do nickname. */
    @FindBy(css = ".input-xl")
    public SelenideElement nicknameInput;

    /** Botão "Continue". */
    @FindBy(xpath = "//button[contains(.,'Continue')]")
    public SelenideElement continueButton;

    /**
     * Escreve e confirma o nickname, se a janela aparecer.
     *
     * @param nickname nickname do jogador convidado
     */
    @Step("Escolher o nickname {nickname} (se for pedido)")
    public void enterNicknameIfAsked(String nickname) {
        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(5));
        } catch (UIAssertionError e) {
            return; // o nickname já estava definido
        }
        pause();
        nicknameInput.setValue(nickname);
        continueButton.shouldBe(visible).click();
    }
}
