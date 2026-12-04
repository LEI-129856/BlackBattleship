package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Page Object da user story US5 - Ver o tabuleiro 10x10 com a frota.
 * <p>
 * Representa os dois tabuleiros do jogo: o do jogador ("Your boats"),
 * com os navios colocados aleatoriamente, e o do adversário.
 */
public class UserStory5 {

    private final WebDriverWait wait;
    private final UserStory4 salaDeJogo;

    @FindBy(css = "app-battleship .current-player .header")
    private WebElement tituloMeuTabuleiro;

    @FindBy(css = "app-battleship .opponent .header")
    private WebElement tituloTabuleiroAdversario;

    @FindBy(css = "app-battleship .current-player table.table-board td")
    private List<WebElement> minhasCasas;

    @FindBy(css = "app-battleship .opponent table.table-board td")
    private List<WebElement> casasAdversario;

    /**
     * Cria a página e inicializa os elementos com a PageFactory.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory5(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.salaDeJogo = new UserStory4(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Começa um jogo contra o robot e espera que os tabuleiros apareçam.
     *
     * @param nickname o nickname do jogador
     */
    public void comecarJogo(String nickname) {
        salaDeJogo.comecarJogoContraRobot(nickname);
        wait.until(d -> d.findElements(By.cssSelector("app-battleship table.table-board")).size() == 2);
    }

    /**
     * Devolve o título do tabuleiro do jogador.
     *
     * @return o texto do título (ex.: "Your boats")
     */
    public String tituloDoMeuTabuleiro() {
        return tituloMeuTabuleiro.getText().trim();
    }

    /**
     * Devolve o título do tabuleiro do adversário.
     *
     * @return o texto do título
     */
    public String tituloDoTabuleiroAdversario() {
        // o título pisca, por isso lê-se o texto mesmo quando está escondido
        return tituloTabuleiroAdversario.getAttribute("textContent").trim();
    }

    /**
     * Conta as casas do tabuleiro do jogador.
     *
     * @return o número de casas
     */
    public int numeroDeCasasDoMeuTabuleiro() {
        return minhasCasas.size();
    }

    /**
     * Conta as casas do tabuleiro do adversário.
     *
     * @return o número de casas
     */
    public int numeroDeCasasDoAdversario() {
        return casasAdversario.size();
    }

    /**
     * Conta as casas ocupadas por navios no tabuleiro do jogador.
     * As casas vazias têm a classe "undefined".
     *
     * @return o número de casas com navio
     */
    public int casasComNavio() {
        return (int) minhasCasas.stream()
                .map(UserStory5::identificadorDoNavio)
                .filter(id -> !id.isEmpty())
                .count();
    }

    /**
     * Devolve a classe que identifica o navio de uma casa, ou uma string vazia
     * se a casa não tiver navio (classes "undefined", "null" ou nenhuma).
     */
    private static String identificadorDoNavio(WebElement td) {
        String id = td.getAttribute("class")
                .replaceAll("cell-\\d+-\\d+", "")
                .replace("ng-star-inserted", "")
                .trim();
        return id.equals("undefined") || id.equals("null") ? "" : id;
    }

    /**
     * Conta quantos navios diferentes existem no tabuleiro do jogador.
     * Cada navio usa uma classe própria nas suas casas.
     *
     * @return o número de navios
     */
    public int numeroDeNavios() {
        Set<String> navios = minhasCasas.stream()
                .map(UserStory5::identificadorDoNavio)
                .filter(id -> !id.isEmpty())
                .collect(Collectors.toSet());
        return navios.size();
    }
}
