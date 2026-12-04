package iscteiul.ista.blackbattleship.torneiosrankings.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

/**
 * Janela de login/registo (US16).
 */
public class LoginDialog extends BasePage {

    /** Campo do email. */
    @FindBy(css = "app-sign-up-dialog input[type='email']")
    public SelenideElement emailInput;

    /** Campo da password. */
    @FindBy(css = "app-sign-up-dialog input[type='password']")
    public SelenideElement passwordInput;

    /** Botão que submete o formulário. */
    @FindBy(css = "app-sign-up-dialog button[type='submit']")
    public SelenideElement submitButton;
}
