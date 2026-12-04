package iscteiul.ista.blackbattleship.torneiosrankings.tests;

import iscteiul.ista.blackbattleship.torneiosrankings.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.torneiosrankings.pages.LoginDialog;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * US16: Como utilizador, quero mudar o idioma do site e fazer login.
 */
@Epic("Torneios e rankings")
@Feature("US16 - Idioma e login")
@Owner("131834")
class UserStory16Test extends BaseTest {

    /**
     * Nas definições, escolher "Português do Brasil" muda o site para /pt-br/.
     */
    @Test
    @Story("Mudar o idioma do site")
    @DisplayName("UserStoryTest16 - mudar o idioma para português")
    @Description("Abre as definições, escolhe Português do Brasil e confirma o novo endereço.")
    void languageCanBeChangedToPortuguese() {
        BattleshipPage page = open(BattleshipPage.URL, BattleshipPage.class);
        page.closeConsentBanner();

        page.openSettings().changeLanguageToPortuguese();

        webdriver().shouldHave(urlContaining("/pt-br/"));
    }

    /**
     * A janela de login mostra email e password e não deixa submeter vazia.
     */
    @Test
    @Story("Fazer login")
    @DisplayName("UserStoryTest16 - login vazio não pode ser submetido")
    @Description("Abre a janela de login e confirma os campos e o botão de submeter desativado.")
    void emptyLoginFormCannotBeSubmitted() {
        BattleshipPage page = open(BattleshipPage.URL, BattleshipPage.class);
        page.closeConsentBanner();

        LoginDialog login = page.openLogin();

        login.emailInput.shouldBe(visible);
        login.passwordInput.shouldBe(visible);
        login.submitButton.shouldBe(disabled);
    }
}
