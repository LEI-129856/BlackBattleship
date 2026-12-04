package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * US16: mudar o idioma do site e fazer login.
 */
class UserStory16Test extends BaseTest {

    /**
     * Muda o idioma para português nas definições e confirma que o site passa para /pt-br/.
     */
    @Test
    void languageCanBeChangedToPortuguese() {
        UserStory16 page = new UserStory16(driver);
        page.open();

        page.changeLanguageToPortuguese();

        assertTrue(driver.getCurrentUrl().contains("/pt-br/"));
    }

    /**
     * Abre a janela de login e confirma que, sem email nem password, não se pode submeter.
     */
    @Test
    void emptyLoginFormCannotBeSubmitted() {
        UserStory16 page = new UserStory16(driver);
        page.open();

        page.openLogin();

        assertTrue(page.loginFieldsVisible());
        assertFalse(page.canSubmitLogin());
    }
}
