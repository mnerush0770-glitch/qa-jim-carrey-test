package ru.bulgakov.qa;

import com.codeborne.selenide.*;
import org.openqa.selenium.chrome.ChromeOptions;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;
import ru.bulgakov.qa.pages.YandexSearchPage;
import ru.bulgakov.qa.pages.YandexSearchResultsPage;
import ru.bulgakov.qa.pagesJimm.WikipediaPage;
import ru.bulgakov.qa.pagesJimm.YandexMainPage;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;

import static com.codeborne.selenide.Selenide.*;

public class QATest2 {

    private String placeholder;

    @Test
    void mentoringPriceShouldBe47000Test() {

        Configuration.holdBrowserOpen = true;
        YandexSearchPage yaSearch = new YandexSearchPage();
        YandexSearchResultsPage yaSearchResults = new YandexSearchResultsPage();
        open("https://ya.ru/", YandexSearchPage.class);
        yaSearch
                .search("bulgakov qa")
                .submit()
                .closeDefaultBrowserSelectWindow()
                .openLink("ivanbulgakovqa.ru")
                .clickPrice()
                .switchToTrainingWindow()
                .clickButtonMenuPay()
                .clickButtonPay()
                .switchToPaymentWindow()
                .checkPrice("47000");
    }


    @Test
    public void searchbiographyJimCarry() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-search-engine-choice-screen");
        Configuration.browserCapabilities = options;
        Configuration.holdBrowserOpen = true;

        YandexMainPage yandexMainPage = new YandexMainPage();
        YandexSearchResultsPage yandexSearchResultsPage = new YandexSearchResultsPage();
        WikipediaPage wikipediaPage = new WikipediaPage();

        open("https://ya.ru/");
        yandexMainPage
                .search("Википедия")
                .submit();
        yandexSearchResultsPage
                .closeDefaultBrowserSelectWindow()
                .openLink("ru.wikipedia.org");
        wikipediaPage

                .searchFor("Джим Керри")
                .verifyAge("64 года");

    }
}