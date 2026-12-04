package iscteiul.ista.blackbattleship.jogorobot.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object da user story US4 - Jogar contra o robot.
 * <p>
 * Representa a sala de jogo que abre depois de escolher "Play vs robot".
 */
public class SalaDeJogoPage extends NicknamePage {

    @FindBy(css = "app-battleship")
    protected SelenideElement jogo;

    @FindBy(css = "app-battleship .opponent .attack-text")
    protected SelenideElement mensagemDeAtaque;

    /**
     * Abre o site, escolhe jogar contra o robot e entra na sala com o nickname dado.
     *
     * @param nickname o nickname do jogador
     */
    @Step("Começar um jogo contra o robot com o nickname {0}")
    public void comecarJogoContraRobot(String nickname) {
        abrir();
        jogarContraRobot();
        escreverNickname(nickname);
        confirmarNickname();
        webdriver().shouldHave(urlContaining("/r/"), Duration.ofSeconds(20));
    }

    /** @return o componente do jogo (tabuleiros e jogadores) */
    public SelenideElement jogo() {
        return jogo;
    }

    /**
     * @return a mensagem que convida o jogador a atacar; como pisca, deve ser lida
     * pelo atributo textContent e não pelo texto visível
     */
    public SelenideElement mensagemDeAtaque() {
        return mensagemDeAtaque;
    }
}
