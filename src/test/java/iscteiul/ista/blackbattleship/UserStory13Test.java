package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * US13: criar um torneio privado e partilhar o link com o grupo.
 * O teste não submete o formulário, para não criar torneios reais no site.
 */
class UserStory13Test extends BaseTest {

    /**
     * Abre o formulário, confirma que sem nome não se pode criar o torneio,
     * escreve o nome e confirma que o botão "Create and share" fica ativo.
     */
    @Test
    void tournamentCanBeCreatedAfterGivingItAName() {
        UserStory13 page = new UserStory13(driver);
        page.open();
        assertFalse(page.canCreate());

        page.writeName("Torneio BlackBattleship");
        page.waitUntilCanCreate();

        assertEquals("Torneio BlackBattleship", page.name());
        assertTrue(page.canCreate());
    }
}
