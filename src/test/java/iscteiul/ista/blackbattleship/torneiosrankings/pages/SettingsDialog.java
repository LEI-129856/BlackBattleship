package iscteiul.ista.blackbattleship.torneiosrankings.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Janela das definições do site, onde se escolhe o idioma (US16).
 */
public class SettingsDialog extends BasePage {

    /** Botão que abre o menu dos idiomas. */
    @FindBy(css = "app-settings-dialog button[aria-haspopup='menu']")
    public SelenideElement languageMenu;

    /** Opção "Português do Brasil" do menu dos idiomas. */
    @FindBy(xpath = "//button[@role='menuitem'][contains(.,'Português do Brasil')]")
    public SelenideElement portugueseOption;

    /**
     * Muda o idioma do site para português e espera que o endereço passe para /pt-br/.
     */
    @Step("Mudar o idioma para Português do Brasil")
    public void changeLanguageToPortuguese() {
        pause();
        languageMenu.shouldBe(visible).click();
        pause();
        portugueseOption.shouldBe(visible).click();
        webdriver().shouldHave(urlContaining("/pt-br/"));
    }
}
