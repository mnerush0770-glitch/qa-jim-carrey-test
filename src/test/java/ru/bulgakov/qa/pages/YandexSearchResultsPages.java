package ru.bulgakov.qa.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import com.codeborne.selenide.Condition;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;

public class YandexSearchResultsPages {

    public YandexSearchResultsPages closeDefaultBrowserSelectWindow() {
        SelenideElement closeBtn = $x("//div[contains(@class, 'DistributionButtonClose')]");

        SelenideElement cancelBtn = $x("//input[@value='cancel']");

        if (cancelBtn.exists()) {
            // Кликаем через JavaScript
            cancelBtn.click(ClickOptions.usingJavaScript());

            if (closeBtn.is(Condition.exist, Duration.ofSeconds(3))) {
                closeBtn.click(ClickOptions.usingJavaScript());
            }

            //  закрываем окно нажимая крестик
            closeBtn = Selenide.$x("//div[contains(@class, 'DistributionButtonClose')]");
            if (closeBtn.exists()) {
                closeBtn.click(ClickOptions.usingJavaScript());

            }
        }
        return this;
    }

    public WikipediaPage openLink(String webSiteName) {
        // Ищем тег <a>, у которого в атрибуте href есть наш сайт
        SelenideElement link = $x("//a[contains(@href, '" + webSiteName + "')]");

        // Кликаем (используем JS-клик на всякий случай, чтобы обойти перекрытия)
        link.click(com.codeborne.selenide.ClickOptions.usingJavaScript());

        // Переключаемся на новую вкладку
        switchTo().window(1);

        return new WikipediaPage();
    }
}
