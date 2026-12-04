package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da user story US6:
 * "Como jogador, quero disparar um míssil simples e ver se acertei (fogo)
 * ou falhei (água)."
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 page;

    /** Abre o browser e começa um jogo contra o robot antes de cada teste. */
    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        page = new UserStory6(driver);
        page.comecarJogo("Marinheiro" + (1000 + (int) (Math.random() * 9000)));
        Thread.sleep(1500);
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** No início do jogo ainda nenhuma casa do adversário foi atingida. */
    @Test
    @DisplayName("US6 - No início nenhuma casa foi atingida")
    public void inicioSemTiros() {
        assertEquals(0, page.casasAtingidas());
        assertFalse(page.casaJaAtingida(5, 5));
    }

    /** Depois de disparar, a casa mostra fogo ou água, mas não os dois. */
    @Test
    @DisplayName("US6 - O tiro mostra acerto ou falha")
    public void tiroMostraResultado() throws InterruptedException {
        page.disparar(5, 5);
        Thread.sleep(1000);

        assertTrue(page.casaJaAtingida(5, 5));
        assertNotEquals(page.acertou(5, 5), page.falhou(5, 5));
    }

    /** Cada tiro em casas diferentes fica marcado no tabuleiro. */
    @Test
    @DisplayName("US6 - Vários tiros ficam marcados no tabuleiro")
    public void variosTirosMarcados() throws InterruptedException {
        page.disparar(0, 0);
        Thread.sleep(800);
        page.disparar(9, 9);
        Thread.sleep(800);
        page.disparar(3, 7);

        assertEquals(3, page.casasAtingidas());
    }
}
