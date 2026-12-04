package iscteiul.ista.blackbattleship.torneiosrankings.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página de criação de um torneio privado de batalha naval (US13).
 */
// page_url = https://papergames.io/en/t/create-tournament?game=Battleships
public class CreateTournamentPage extends BasePage {

    /** Endereço do formulário de criação de torneio. */
    public static final String URL = "https://papergames.io/en/t/create-tournament?game=Battleships";

    /** Campo do nome do torneio. */
    @FindBy(id = "tf-name")
    public SelenideElement nameInput;

    /** Botão "Create and share". */
    @FindBy(css = "button.tf__cta-btn")
    public SelenideElement createButton;

    /**
     * Escreve o nome do torneio.
     *
     * @param name nome do torneio
     */
    @Step("Escrever o nome do torneio: {name}")
    public void writeName(String name) {
        pause();
        nameInput.shouldBe(visible).click();
        nameInput.setValue(name);
    }
}
