package iscteiul.ista.blackbattleship.torneiosrankings.tests;

import iscteiul.ista.blackbattleship.torneiosrankings.pages.CreateTournamentPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Selenide.open;

/**
 * US13: Como jogador, quero criar um torneio privado e partilhar o link com o grupo.
 */
@Epic("Torneios e rankings")
@Feature("US13 - Torneio privado")
@Owner("131834")
class UserStory13Test extends BaseTest {

    /**
     * Sem nome não se pode criar o torneio; depois de escrever o nome,
     * o botão "Create and share" fica ativo.
     * O formulário não é submetido, para não criar torneios reais no site.
     */
    @Test
    @Story("Criar um torneio privado")
    @DisplayName("UserStoryTest13 - o torneio só pode ser criado depois de ter nome")
    @Description("Abre o formulário de torneio, confirma que o botão está desativado, escreve o nome e confirma que fica ativo.")
    void tournamentCanBeCreatedAfterGivingItAName() {
        CreateTournamentPage page = open(CreateTournamentPage.URL, CreateTournamentPage.class);
        page.closeConsentBanner();

        page.createButton.shouldBe(disabled);

        page.writeName("Torneio BlackBattleship");

        page.nameInput.shouldHave(value("Torneio BlackBattleship"));
        page.createButton.shouldBe(enabled);
    }
}
