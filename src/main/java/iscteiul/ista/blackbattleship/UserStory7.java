package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/**
 * Page Object da <b>US7</b>: «Como jogador, quero voltar a disparar quando acerto num navio.»
 * <p>
 * Acrescenta à {@link BattleshipPage} as operações específicas deste cenário: disparar até obter
 * o primeiro acerto e disparar numa casa ainda não atingida.
 */
public class UserStory7 extends BattleshipPage {

    /** @param driver o WebDriver já iniciado */
    public UserStory7(WebDriver driver) {
        super(driver);
    }

    /**
     * Dispara em casas alternadas (padrão de xadrez, que garante acertar em todos os navios)
     * até haver um acerto, esperando a vez do jogador antes de cada tiro.
     *
     * @return as coordenadas {@code [linha, coluna]} do primeiro acerto
     * @throws IllegalStateException se não houver nenhum acerto (não deveria acontecer)
     */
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
     * Dispara na primeira casa ainda não atingida do tabuleiro do adversário, <b>sem esperar pela
     * vez do jogador</b>, e espera até 3 segundos que o tiro fique registado (no máximo dois cliques).
     * Se o tiro não for aceite é porque a vez já passou para o robot.
     *
     * @return as coordenadas {@code [linha, coluna]} do tiro
     */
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
                        } catch (org.openqa.selenium.WebDriverException e) {
                            clickWithJavascript(r, c);
                        }
                    } else {
                        clickWithJavascript(r, c);
                    }
                    try {
                        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofMillis(1500))
                                .until(d -> isShot(r, c));
                        return new int[]{r, c};
                    } catch (org.openqa.selenium.TimeoutException ignored) {
                        // tenta outra vez
                    }
                }
                return new int[]{r, c};
            }
        }
        throw new IllegalStateException("Não há casas livres");
    }

    private void clickWithJavascript(int row, int col) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "var t=arguments[0].querySelector('svg')||arguments[0];"
                        + "t.dispatchEvent(new MouseEvent('click',{bubbles:true}))", cell(row, col));
    }
}
