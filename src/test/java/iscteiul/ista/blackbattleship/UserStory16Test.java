package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * US16: mudar o idioma do site e fazer login.
 */
class UserStory16Test extends BaseTest {

    @Test
    void languageCanBeChangedToPortuguese() {
        UserStory16 page = new UserStory16(driver);
        page.open();

        page.changeLanguageToPortuguese();

        assertTrue(driver.getCurrentUrl().contains("/pt-br/"));
    }

    @Test
    void emptyLoginFormCannotBeSubmitted() {
        UserStory16 page = new UserStory16(driver);
        page.open();

        page.openLogin();

        assertTrue(page.loginFieldsVisible());
        assertFalse(page.canSubmitLogin());
    }
}
