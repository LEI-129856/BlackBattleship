package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object do idioma e do login (US16).
 */
public class UserStory16 extends BasePage {

    private static final String URL = "https://papergames.io/en/battleship";

    private final By loginButton = By.xpath("//button[normalize-space()='Login']");
    private final By settingsButton = By.xpath("//button[normalize-space()='Login']"
            + "/ancestor::*[.//button[contains(@class,'mat-mdc-icon-button')]][1]"
            + "//button[contains(@class,'mat-mdc-icon-button')]");
    private final By languageMenu = By.cssSelector("app-settings-dialog button[aria-haspopup='menu']");
    private final By portuguese = By.xpath("//button[@role='menuitem'][contains(.,'Português do Brasil')]");
    private final By email = By.cssSelector("app-sign-up-dialog input[type='email']");
    private final By password = By.cssSelector("app-sign-up-dialog input[type='password']");
    private final By submit = By.cssSelector("app-sign-up-dialog button[type='submit']");

    /** @param driver browser usado no teste */
    public UserStory16(WebDriver driver) {
        super(driver);
    }

    /** Abre a página do jogo em inglês. */
    public void open() {
        driver.get(URL);
        closeConsentBanner();
    }

    /** Muda o idioma para português nas definições. */
    public void changeLanguageToPortuguese() {
        click(settingsButton);
        click(languageMenu);
        click(portuguese);
        wait.until(ExpectedConditions.urlContains("/pt-br/"));
    }

    /** Abre a janela de login. */
    public void openLogin() {
        click(loginButton);
    }

    /** @return true se os campos de email e password estiverem visíveis */
    public boolean loginFieldsVisible() {
        return visible(email).isDisplayed() && visible(password).isDisplayed();
    }

    /** @return true se for possível submeter o formulário */
    public boolean canSubmitLogin() {
        return visible(submit).isEnabled();
    }
}
