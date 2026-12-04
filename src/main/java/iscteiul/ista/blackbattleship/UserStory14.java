package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Page Object do leaderboard diário (US14).
 */
public class UserStory14 extends BasePage {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final Pattern COUNTDOWN =
            Pattern.compile("Daily leaderboard, ends in\\s+(\\d{1,2}:\\d{2}:\\d{2})");

    private final By rows = By.cssSelector("app-tournament-leaderboard tr");
    private final By body = By.tagName("body");

    /** @param driver browser usado no teste */
    public UserStory14(WebDriver driver) {
        super(driver);
    }

    /** Abre a página do jogo. */
    public void open() {
        driver.get(URL);
        closeConsentBanner();
    }

    /** @return número de jogadores no leaderboard diário */
    public int players() {
        return atLeast(rows, 1).size();
    }

    /** @return o tempo que falta para o leaderboard acabar (hh:mm:ss) */
    public String timeLeft() {
        return wait.until(d -> {
            Matcher m = COUNTDOWN.matcher(d.findElement(body).getText());
            return m.find() ? m.group(1) : null;
        });
    }

    /** Espera que o contador avance.
     * @param previous valor lido anteriormente
     * @return o novo valor
     */
    public String waitForNewTime(String previous) {
        return wait.until(d -> {
            String now = timeLeft();
            return now.equals(previous) ? null : now;
        });
    }
}
