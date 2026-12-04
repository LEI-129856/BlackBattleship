package iscteiul.ista.blackbattleship.torneiosrankings.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementNotFound;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Elementos e operações comuns a todas as páginas do papergames.io.
 * Os campos com {@link FindBy} são preenchidos pela Page Factory do Selenide
 * quando a página é criada com {@code Selenide.page(...)} ou {@code Selenide.open(url, Classe.class)}.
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
        } catch (ElementNotFound e) {
            // o aviso não apareceu
        }
    }

    /**
     * Pequena pausa para que a execução se pareça com a de uma pessoa a usar o site.
     */
    protected void pause() {
        sleep(800);
    }
}
