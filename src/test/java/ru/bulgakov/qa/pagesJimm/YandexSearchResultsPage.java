package ru.bulgakov.qa.pagesJimm;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class YandexSearchResultsPage {
    private final SelenideElement closeWindow = $x("//*[contains(text(), 'Не сейчас')]");
    private final SelenideElement closeWindow2 = $x("//button[contains(., 'Продолжить')]");

    public YandexSearchResultsPage closeDefaultBrowserSelectWindow() {
        try {
            closeWindow.shouldBe(visible, Duration.ofSeconds(5));

            closeWindow.click(ClickOptions.usingJavaScript());

            closeWindow2.click(ClickOptions.usingJavaScript());

            return this;
        }

        public YandexSearchResultsPage openLink (String webSiteName){
            $(byText("ru.wikipedia.org")).click();
        }

        return this;
    }

    public YandexSearchResultsPage switchToTrainingWindow() {
        switchTo().window(1);

        return this;
    }
}