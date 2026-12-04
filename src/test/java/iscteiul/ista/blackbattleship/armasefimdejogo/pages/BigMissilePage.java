package iscteiul.ista.blackbattleship.armasefimdejogo.pages;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import java.time.Duration;

/**
 * Página da <b>US8</b>: «Como jogador, quero usar o míssil grande (cruz de 5 casas)
 * para atingir uma área maior.»
 */
public class BigMissilePage extends GamePage {

    /**
     * Seleciona o míssil grande e dispara-o sobre a casa central indicada.
     *
     * @param row linha do centro da cruz (1 a 8, para a cruz caber no tabuleiro)
     * @param col coluna do centro da cruz (1 a 8)
     */
    @Step("Disparar o míssil grande sobre ({0}, {1})")
    public void fireBigMissileAt(int row, int col) {
        waitForMyTurn();
        selectWeapon(WEAPON_BIG);
        fireAt(row, col);
    }

    /** @return {@code true} se centro, norte, sul, este e oeste da cruz foram atingidos */
    public boolean isCrossMarked(int row, int col) {
        return isShot(row, col) && isShot(row - 1, col) && isShot(row + 1, col)
                && isShot(row, col - 1) && isShot(row, col + 1);
    }

    /** Espera até as 5 casas da cruz ficarem marcadas. */
    @Step("Esperar que a cruz centrada em ({0}, {1}) fique marcada")
    public void waitForCross(int row, int col) {
        Selenide.Wait().withTimeout(Duration.ofSeconds(15)).until(d -> isCrossMarked(row, col));
    }
}
