package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da user story US5:
 * "Como jogador, quero ver o meu tabuleiro 10x10 com a frota colocada
 * aleatoriamente para começar logo a jogar."
 */
public class UserStory5Test {

    private WebDriver driver;
    private UserStory5 page;

    /** Abre o browser e começa um jogo contra o robot antes de cada teste. */
    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        page = new UserStory5(driver);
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

    /** Aparecem os dois tabuleiros com os títulos certos. */
    @Test
    @DisplayName("US5 - Aparecem o meu tabuleiro e o do adversário")
    public void doisTabuleirosVisiveis() {
        assertEquals("Your boats", page.tituloDoMeuTabuleiro());
        assertTrue(page.tituloDoTabuleiroAdversario().contains("Your opponent's boats"));
    }

    /** Os dois tabuleiros têm 10x10 casas. */
    @Test
    @DisplayName("US5 - Os tabuleiros têm 10x10 casas")
    public void tabuleirosDezPorDez() {
        assertEquals(100, page.numeroDeCasasDoMeuTabuleiro());
        assertEquals(100, page.numeroDeCasasDoAdversario());
    }

    /** A frota tem 5 navios (5, 4, 3, 3 e 2 casas), ou seja 17 casas. */
    @Test
    @DisplayName("US5 - A frota tem 5 navios e 17 casas")
    public void frotaColocada() {
        assertEquals(5, page.numeroDeNavios());
        assertEquals(17, page.casasComNavio());
    }
}
