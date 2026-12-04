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
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da user story US3:
 * "Como jogador, quero definir um nickname para ser identificado no jogo."
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    /** Abre o browser na página inicial antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        page = new UserStory3(driver);
        page.abrir();
        page.recusarCookies();
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Ao escolher jogar, aparece a janela para escrever o nickname. */
    @Test
    @DisplayName("US3 - Aparece a janela para escolher o nickname")
    public void apareceJanelaNickname() throws InterruptedException {
        page.carregarJogarContraRobot();
        Thread.sleep(1000);

        assertTrue(page.janelaNicknameVisivel());
    }

    /** Um nickname com menos de 3 caracteres não é aceite. */
    @Test
    @DisplayName("US3 - Nickname demasiado curto não é aceite")
    public void nicknameCurtoInvalido() throws InterruptedException {
        page.carregarJogarContraRobot();
        page.escreverNickname("ab");
        Thread.sleep(1000);

        assertFalse(page.nicknameValido());
    }

    /** O nickname escolhido aparece no topo do jogo. */
    @Test
    @DisplayName("US3 - O nickname escolhido aparece no jogo")
    public void nicknameApareceNoJogo() throws InterruptedException {
        String nickname = "Marinheiro" + (1000 + (int) (Math.random() * 9000));

        page.carregarJogarContraRobot();
        page.escreverNickname(nickname);
        Thread.sleep(1000);
        page.confirmarNickname();

        assertEquals(nickname, page.nomeDoJogador());
    }
}
