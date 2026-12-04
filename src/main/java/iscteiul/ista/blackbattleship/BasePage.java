package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Operações comuns às páginas do papergames.io.
 */
public class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * @param driver browser usado no teste
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Fecha o aviso de consentimento, caso apareça.
     */
    public void closeConsentBanner() {
        By deny = By.cssSelector("button.fc-cta-do-not-consent");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(deny)).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(deny));
        } catch (org.openqa.selenium.TimeoutException e) {
            // o aviso não apareceu
        }
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        pause();
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected List<WebElement> atLeast(By locator, int count) {
        return wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locator, count - 1));
    }

    /** Pequena pausa para a execução se parecer com a de uma pessoa. */
    protected void pause() {
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
