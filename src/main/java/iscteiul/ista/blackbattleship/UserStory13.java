package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object da criação de torneios (US13).
 */
public class UserStory13 extends BasePage {

    private static final String URL = "https://papergames.io/en/t/create-tournament?game=Battleships";

    private final By nameInput = By.id("tf-name");
    private final By createButton = By.cssSelector("button.tf__cta-btn");

    /** @param driver browser usado no teste */
    public UserStory13(WebDriver driver) {
        super(driver);
    }

    /** Abre o formulário de criação de torneio. */
    public void open() {
        driver.get(URL);
        closeConsentBanner();
    }

    /** @param name nome do torneio */
    public void writeName(String name) {
        pause();
        visible(nameInput).sendKeys(name);
    }

    /** @return o texto escrito no campo do nome */
    public String name() {
        return visible(nameInput).getAttribute("value");
    }

    /** @return true se o botão "Create and share" estiver ativo */
    public boolean canCreate() {
        return visible(createButton).isEnabled();
    }

    /** Espera que o botão "Create and share" fique ativo. */
    public void waitUntilCanCreate() {
        wait.until(d -> d.findElement(createButton).isEnabled());
    }
}
