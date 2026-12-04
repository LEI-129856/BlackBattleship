package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/**
 * Page Object da <b>US9</b>: «Como jogador, quero apanhar presentes no tabuleiro para ganhar
 * armas extra (chuva de mísseis, míssil nuclear).»
 * <p>
 * Os presentes surgem aleatoriamente «após algumas jogadas», pelo que o teste precisa de jogar
 * até um presente aparecer.
 */
public class UserStory9 extends BattleshipPage {

    /** @param driver o WebDriver já iniciado */
    public UserStory9(WebDriver driver) {
        super(driver);
    }

    /**
     * Dispara em casas alternadas até aparecer um presente no tabuleiro do adversário
     * (ou até se esgotarem as casas do padrão de xadrez).
     *
     * @return as coordenadas {@code [linha, coluna]} do presente, ou {@code null} se não apareceu
     */
    public int[] playUntilGiftAppears() {
        for (int row = 0; row < 10; row++) {
            for (int col = row % 2; col < 10; col += 2) {
                int[] gift = findGift();
                if (gift != null) {
                    return gift;
                }
                waitForMyTurn();
                gift = findGift();
                if (gift != null) {
                    return gift;
                }
                if (!isShot(row, col)) {
                    selectWeapon(WEAPON_SIMPLE);
                    fireAt(row, col);
                    waitForShotResult(row, col);
                }
            }
        }
        return findGift();
    }

    /** Dispara o míssil simples sobre a casa do presente, para o apanhar. */
    public void pickUpGift(int[] gift) {
        waitForMyTurn();
        selectWeapon(WEAPON_SIMPLE);
        fireAt(gift[0], gift[1]);
        waitForShotResult(gift[0], gift[1]);
    }
}
