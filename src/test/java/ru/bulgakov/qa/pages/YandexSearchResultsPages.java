package ru.bulgakov.qa.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;

public class YandexSearchResultsPages {

    public YandexSearchResultsPages closeDefaultBrowserSelectWindow() {

        SelenideElement cancelBtn = $x("//input[@value='cancel']");

        if (cancelBtn.exists()) {
            // 3. Кликаем через JavaScript
            cancelBtn.click(ClickOptions.usingJavaScript());

            // Ждем, чтобы интерфейс обновился
            com.codeborne.selenide.Selenide.sleep(1000);

            // 4. Если вылезает крестик, закрываем и его
            SelenideElement closeBtn = $x("//div[contains(@class, 'DistributionButtonClose')]");
            if (closeBtn.exists()) {
                closeBtn.click(ClickOptions.usingJavaScript());
            }

        SelenideElement continueBtn = $x("//button[contains(., 'Продолжить')]");
        if (continueBtn.exists()) {
            continueBtn.click(ClickOptions.usingJavaScript());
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
