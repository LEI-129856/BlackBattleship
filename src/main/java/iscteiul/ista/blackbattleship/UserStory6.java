package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da user story US6 - Disparar um míssil simples.
 * <p>
 * Representa o tabuleiro do adversário, onde o jogador dispara.
 * Um acerto aparece como fogo (elemento com a classe "hit") e
 * uma falha aparece como água (círculo com a classe "no-hit").
 */
public class UserStory6 {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final UserStory4 salaDeJogo;

    /**
     * Cria a página e inicializa os elementos com a PageFactory.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        this.salaDeJogo = new UserStory4(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Começa um jogo contra o robot e espera pela vez de atacar.
     *
     * @param nickname o nickname do jogador
     */
    public void comecarJogo(String nickname) {
        salaDeJogo.comecarJogoContraRobot(nickname);
        salaDeJogo.mensagemDeAtaque();
    }

    private WebElement casaDoAdversario(int linha, int coluna) {
        return driver.findElement(By.cssSelector(
                "app-battleship .opponent table.table-board td.cell-" + linha + "-" + coluna));
    }

    /**
     * Indica se uma casa do adversário já mostra o resultado de um tiro.
     *
     * @param linha  linha da casa (0 a 9)
     * @param coluna coluna da casa (0 a 9)
     * @return true se a casa mostrar acerto ou falha
     */
    public boolean casaJaAtingida(int linha, int coluna) {
        return acertou(linha, coluna) || falhou(linha, coluna);
    }

    /**
     * Dispara um míssil simples sobre uma casa do adversário e espera pelo
     * resultado. Se ainda for a vez do robot, volta a tentar até poder jogar.
     *
     * @param linha  linha da casa (0 a 9)
     * @param coluna coluna da casa (0 a 9)
     */
    public void disparar(int linha, int coluna) {
        try {
            esperarResultado(linha, coluna);
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new AssertionError("Sem resultado na casa " + linha + "-" + coluna + ": "
                    + casaDoAdversario(linha, coluna).getAttribute("outerHTML"), e);
        }
    }

    private void esperarResultado(int linha, int coluna) {
        wait.until(d -> {
            if (!casaJaAtingida(linha, coluna)) {
                casaDoAdversario(linha, coluna).click();
            }
            try {
                Thread.sleep(700);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return casaJaAtingida(linha, coluna);
        });
    }

    /**
     * Indica se o tiro numa casa acertou num navio (fogo).
     *
     * @param linha  linha da casa (0 a 9)
     * @param coluna coluna da casa (0 a 9)
     * @return true se houve acerto
     */
    public boolean acertou(int linha, int coluna) {
        WebElement casa = casaDoAdversario(linha, coluna);
        // uma casa com navio atingido deixa de ter a classe "null"
        return !casa.findElements(By.cssSelector(".hit")).isEmpty()
                || !casa.getAttribute("class").contains("null");
    }

    /**
     * Indica se o tiro numa casa caiu na água.
     *
     * @param linha  linha da casa (0 a 9)
     * @param coluna coluna da casa (0 a 9)
     * @return true se o tiro falhou
     */
    public boolean falhou(int linha, int coluna) {
        return !casaDoAdversario(linha, coluna).findElements(By.cssSelector("svg.no-hit")).isEmpty();
    }

    /**
     * Conta as casas do adversário que já foram atingidas (acertos e falhas).
     *
     * @return o número de casas atingidas
     */
    public int casasAtingidas() {
        return driver.findElements(By.cssSelector(
                "app-battleship .opponent table.table-board td .hit, "
                        + "app-battleship .opponent table.table-board td svg.no-hit")).size();
    }
}
