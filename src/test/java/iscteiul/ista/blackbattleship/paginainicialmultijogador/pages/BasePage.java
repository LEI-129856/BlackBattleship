package iscteiul.ista.blackbattleship.paginainicialmultijogador.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;

/**
 * Elementos e operações comuns às páginas do papergames.io
 * usadas na suite "Página inicial e multijogador".
 * <p>
 * Os campos anotados com {@link FindBy} são preenchidos pela Page Factory do Selenide
 * quando a página é criada com {@code Selenide.page(...)} ou {@code Selenide.open(url, Classe.class)}.
 *
 * @author Rafael Passinhas (129881)
 */
public abstract class BasePage {

    /** Botão "Do not consent" do aviso de privacidade. */
    @FindBy(css = "button.fc-cta-do-not-consent")
    protected SelenideElement denyConsentButton;

    /**
     * Fecha o aviso de consentimento, caso apareça (nem sempre aparece).
     */
    @Step("Recusar o aviso de consentimento")
    public void closeConsentBanner() {
        try {
            denyConsentButton.shouldBe(visible, Duration.ofSeconds(5)).click();
            denyConsentButton.should(disappear);
        } catch (UIAssertionError e) {
            // o aviso não apareceu
        }
    }

    /**
     * Pequena pausa para que a execução se pareça com a de uma pessoa a usar o site.
     */
    protected void pause() {
        Selenide.sleep(800);
    }
}
