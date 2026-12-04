package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

// page_url = https://www.jetbrains.com/
public class MainPage {
    // Botão "Accept All" do banner de cookies
    public SelenideElement acceptCookiesButton = $("button.ch2-allow-all-btn");

    // Menu "Products" (substituiu o antigo "Developer Tools")
    public SelenideElement productsMenu =
            $("[data-test='main-menu-item'][data-test-marker='Products'] [data-test='main-menu-item-action']");
    public SelenideElement productsSubmenu =
            $("[data-test='main-menu-item'][data-test-marker='Products'] [data-test='main-submenu']");
    public SelenideElement findYourToolsButton =
            $("[data-test='main-menu-item'][data-test-marker='Products'] [data-test='suggestion-link']");

    // Pesquisa
    public SelenideElement searchButton = $("[data-test='site-header-search-action']");
    public SelenideElement searchInput = $("input[placeholder*='advanced search']");
}