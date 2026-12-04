package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object do ranking geral dos últimos 30 dias (US15).
 */
public class UserStory15 extends BasePage {

    private static final String URL = "https://papergames.io/en/battleship";

    private final By area = By.cssSelector(".area-ranka");
    private final By scoreHeader = By.cssSelector("app-ranka-leaderboard th:last-child");
    private final By playerRows = By.xpath("//app-ranka-leaderboard//tr[td]");

    /** @param driver browser usado no teste */
    public UserStory15(WebDriver driver) {
        super(driver);
    }

    /** Abre a página do jogo. */
    public void open() {
        driver.get(URL);
        closeConsentBanner();
    }

    /** @return o texto da área do ranking */
    public String rankingText() {
        atLeast(playerRows, 1);
        return visible(area).getText();
    }

    /** @return o título da coluna das pontuações */
    public String scoreColumnTitle() {
        return visible(scoreHeader).getText().trim();
    }

    /** @return número de jogadores no ranking */
    public int players() {
        return atLeast(playerRows, 1).size();
    }
}
