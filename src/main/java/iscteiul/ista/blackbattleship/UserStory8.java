package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/**
 * Page Object da <b>US8</b>: «Como jogador, quero usar o míssil grande (cruz de 5 casas)
 * para atingir uma área maior.»
 */
public class UserStory8 extends BattleshipPage {

    /** @param driver o WebDriver já iniciado */
    public UserStory8(WebDriver driver) {
        super(driver);
    }

    /**
     * Seleciona o míssil grande e dispara-o sobre a casa central indicada.
     *
     * @param row linha do centro da cruz (1 a 8, para a cruz caber no tabuleiro)
     * @param col coluna do centro da cruz (1 a 8)
     */
    public void fireBigMissileAt(int row, int col) {
        waitForMyTurn();
        selectWeapon(WEAPON_BIG);
        fireAt(row, col);
    }

    /**
     * Verifica se as 5 casas da cruz centrada em ({@code row}, {@code col}) ficaram marcadas.
     *
     * @return {@code true} se centro, norte, sul, este e oeste foram atingidos
     */
    public boolean isCrossMarked(int row, int col) {
        return isShot(row, col) && isShot(row - 1, col) && isShot(row + 1, col)
                && isShot(row, col - 1) && isShot(row, col + 1);
    }

    /** Espera até as 5 casas da cruz ficarem marcadas. */
    public void waitForCross(int row, int col) {
        wait.until(d -> isCrossMarked(row, col));
    }
}
