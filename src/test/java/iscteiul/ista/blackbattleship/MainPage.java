package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;

// page_url = https://www.jetbrains.com/
public class MainPage {
    public SelenideElement cookiesDenyButton = $(".ch2-deny-all-btn");
    public SelenideElement toolsMenu = $x("//div[@data-test='main-menu-item' and @data-test-marker='Products']");
    public SelenideElement subMenu = $$("div[data-test='main-submenu']").findBy(visible);
    public SelenideElement findYourToolsButton = $$("[data-test='suggestion-link']").findBy(visible);
    public SelenideElement searchButton = $("[data-test='site-header-search-action']");
    public SelenideElement searchInput = $("input[data-test-id='search-input']");

    public void closeCookiesBanner() {
        if (cookiesDenyButton.exists() && cookiesDenyButton.isDisplayed()) {
            cookiesDenyButton.click();
        }
    }
}
