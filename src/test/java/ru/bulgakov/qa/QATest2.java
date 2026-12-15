package ru.bulgakov.qa;

import org.openqa.selenium.chrome.ChromeOptions;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;
import ru.bulgakov.qa.pages.*;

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
                . closeDefaultBrowserSelectWindow()
                .openLink("ivanbulgakovqa.ru")
                .clickPrice()
                .switchToTrainingWindow()
                .clickButtonMenuPay()
                .clickButtonPay()
                .switchToPaymentWindow()
                .checkPrice("47000");
    }


    @Test
    public void shouldVerifyCarreyAgeIs64() {

        //Configuration.holdBrowserOpen = true;
        YandexMainPage yandexMainPage = new YandexMainPage();
        YandexSearchResultsPages yandexSearchResultsPages = new YandexSearchResultsPages();
        WikipediaPage wikipediaPage = new WikipediaPage();

        open("https://ya.ru/");
        yandexMainPage
                .search("Википедия")
                .submit();
        WikipediaPage wikipediaPage1 = yandexSearchResultsPages
                .closeDefaultBrowserSelectWindow()
                .openLink("ru.wikipedia.org");
        wikipediaPage

                .searchFor("Джим Керри")
                .verifyAge("64 года");

    }
}