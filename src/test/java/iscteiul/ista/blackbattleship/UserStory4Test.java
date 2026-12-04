package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da user story US4:
 * "Como jogador, quero jogar contra o robot para treinar a qualquer hora."
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 page;
    private String nickname;

    /** Abre o browser e começa um jogo contra o robot antes de cada teste. */
    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        page = new UserStory4(driver);
        nickname = "Marinheiro" + (1000 + (int) (Math.random() * 9000));
        page.comecarJogoContraRobot(nickname);
        Thread.sleep(1500);
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** O jogo abre numa sala própria com o tabuleiro visível. */
    @Test
    @DisplayName("US4 - O jogo contra o robot abre numa sala")
    public void jogoAbreNumaSala() {
        assertTrue(page.urlAtual().contains("/r/"));
        assertTrue(page.jogoVisivel());
    }

    /** Na sala estão dois jogadores: eu e o robot. */
    @Test
    @DisplayName("US4 - Há um adversário robot na sala")
    public void existeAdversarioRobot() {
        List<String> nomes = page.nomesDosJogadores();

        assertEquals(2, nomes.size());
        assertEquals(nickname, nomes.get(0));
        assertFalse(nomes.get(1).isBlank());
        assertNotEquals(nickname, nomes.get(1));
    }

    /** No início o jogador é convidado a atacar o robot. */
    @Test
    @DisplayName("US4 - O jogador é convidado a atacar")
    public void jogadorConvidadoAAtacar() {
        assertEquals("Attack your opponent!", page.mensagemDeAtaque());
    }
}
