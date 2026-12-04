package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

// page_url = https://www.jetbrains.com/
public class MainPage {
    // o menu "Developer Tools" passou a chamar-se "Products"
    public SelenideElement toolsMenu = $x("//div[@data-test='main-menu-item' and @data-test-marker='Products']");
    public SelenideElement toolsSubmenu = toolsMenu.$("[data-test='main-submenu']");
    // o botão "Find your tool" fica tapado por um link transparente, que é o que recebe o clique
    public SelenideElement findYourToolsButton = toolsSubmenu.$("a[data-test='suggestion-link']");

    public SelenideElement searchButton = $("[data-test='site-header-search-action']");
    public SelenideElement searchInput = $("input[data-test-id='search-input']");
    public SelenideElement fullSearchButton = $("button[data-test='full-search-button']");

    public SelenideElement productsPageTitle = $("h1");

    public SelenideElement denyCookiesButton =
            $x("//button[contains(@class,'ch2-deny-all-btn') or normalize-space(.)='Deny All']");
}
