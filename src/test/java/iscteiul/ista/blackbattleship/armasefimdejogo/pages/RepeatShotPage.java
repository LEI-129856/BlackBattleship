package iscteiul.ista.blackbattleship.armasefimdejogo.pages;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

/**
 * Página da <b>US7</b>: «Como jogador, quero voltar a disparar quando acerto num navio.»
 */
public class RepeatShotPage extends GamePage {

    /**
     * Dispara em casas alternadas (padrão de xadrez, que garante acertar em todos os navios)
     * até haver um acerto, esperando a vez do jogador antes de cada tiro.
     *
     * @return as coordenadas {@code [linha, coluna]} do primeiro acerto
     */
    @Step("Disparar até obter o primeiro acerto")
    public int[] fireUntilFirstHit() {
        for (int row = 0; row < 10; row++) {
            for (int col = row % 2; col < 10; col += 2) {
                waitForMyTurn();
                if (isShot(row, col)) {
                    continue;
                }
                fireAt(row, col);
                if (waitForShotResult(row, col)) {
                    return new int[]{row, col};
                }
            }
        }
        throw new IllegalStateException("Nenhum acerto no tabuleiro");
    }

    /**
     * Dispara na primeira casa ainda não atingida, <b>sem esperar pela vez do jogador</b>, e
     * espera até 3 segundos que o tiro fique registado. Se o tiro não for aceite é porque a vez
     * já passou para o robot.
     *
     * @return as coordenadas {@code [linha, coluna]} do tiro
     */
    @Step("Disparar logo na primeira casa livre")
    public int[] fireAtFirstFreeCellQuickly() {
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                final int r = row;
                final int c = col;
                if (isShot(r, c)) {
                    continue;
                }
                for (int attempt = 0; attempt < 2; attempt++) {
                    if (attempt == 0) {
                        try {
                            cell(r, c).click();
                        } catch (RuntimeException | AssertionError e) {
                            jsClick(r, c);
                        }
                    } else {
                        jsClick(r, c);
                    }
                    try {
                        Selenide.Wait().withTimeout(Duration.ofMillis(1500)).until(d -> isShot(r, c));
                        return new int[]{r, c};
                    } catch (TimeoutException ignored) {
                        // tenta outra vez
                    }
                }
                return new int[]{r, c};
            }
        }
        throw new IllegalStateException("Não há casas livres");
    }
}
