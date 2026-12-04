package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object da user story US4 - Jogar contra o robot.
 * <p>
 * Representa a sala de jogo que abre depois de escolher "Play vs robot"
 * e de indicar o nickname. Reutiliza a página da US3 para entrar no jogo.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final UserStory3 paginaInicial;

    @FindBy(css = "app-room-players .text-truncate")
    private List<WebElement> playerNames;

    @FindBy(css = "app-battleship")
    private WebElement jogo;

    @FindBy(css = "app-battleship .opponent .attack-text")
    private WebElement mensagemAtaque;

    /**
     * Cria a página e inicializa os elementos com a PageFactory.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.paginaInicial = new UserStory3(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Abre o site, escolhe "Play vs robot" e entra com o nickname indicado.
     *
     * @param nickname o nickname do jogador
     */
    public void comecarJogoContraRobot(String nickname) {
        paginaInicial.abrir();
        paginaInicial.recusarCookies();
        paginaInicial.carregarJogarContraRobot();
        paginaInicial.escreverNickname(nickname);
        paginaInicial.confirmarNickname();
        wait.until(ExpectedConditions.urlContains("/r/"));
    }

    /**
     * Devolve o endereço atual da sala de jogo.
     *
     * @return o URL atual
     */
    public String urlAtual() {
        return driver.getCurrentUrl();
    }

    /**
     * Indica se o tabuleiro do jogo está visível.
     *
     * @return true se o jogo estiver visível
     */
    public boolean jogoVisivel() {
        return wait.until(ExpectedConditions.visibilityOf(jogo)).isDisplayed();
    }

    /**
     * Devolve os nomes dos dois jogadores mostrados no topo da sala.
     *
     * @return lista com o nome do jogador e o do adversário
     */
    public List<String> nomesDosJogadores() {
        wait.until(d -> d.findElements(By.cssSelector("app-room-players .text-truncate")).size() >= 2);
        return playerNames.stream().map(e -> e.getText().trim()).toList();
    }

    /**
     * Devolve a mensagem que indica que é a vez do jogador atacar.
     *
     * @return o texto da mensagem (ex.: "Attack your opponent!")
     */
    public String mensagemDeAtaque() {
        // a mensagem pisca, por isso espera-se que exista e lê-se o texto mesmo escondido
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("app-battleship .opponent .attack-text")));
        return mensagemAtaque.getAttribute("textContent").trim();
    }
}
