package ru.bulgakov.qa;

import com.codeborne.selenide.*;
import org.openqa.selenium.chrome.ChromeOptions;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static java.lang.Thread.sleep;

public class QATest {

    private String placeholder;

    @Test
    void mentoringPriceShouldBe47000Test() {

        /*
         * Тест-кейс - проверить, что цена обучения - 47000 рублей
         * 1. открыть поисковик (Яндекс)
         * 2. ВВести данные с сайта (bulgakov qa)
         * 3. нажать кнопку поиск
         * 4. в поиске найти нужный сайт и кликнуть на него
         * 5. нажать на кнопку "стоимость"
         *
         * 10. проверить что к оплате 47000 рублей
         * */
        Configuration.holdBrowserOpen = true;

        open("https://ya.ru/");
        $("#text").setValue("bulgakov qa");
        $("[type=submit]").click();
        $("DistriutionButtonClose").click();
        $(byText("ivanbulgakovqa.ru")).click();

        switchTo().window(1);
        $$(".t-menu__list li").last().click(); // xpath
        $x("/html/body/div[1]/div[42]/div/div/div[32]/div/a").click();
        $(byText("Беру оплачивать")).click();

        switchTo().window(2);
        $(".styles_price__2lruq").$("h2").shouldHave(text("₽ 47 000 "));

    }


    @Test
    public void searchbiographyJimCarry() {
        /*
         * Тест-кейс - найти биографию Джима Керри
         * 1. открыть поисковик (Яндекс)
         * 2. ВВести в поиск (Википедия)
         * 3. нажать кнопку поиск
         * 4. в поиске найти нужный сайт и кликнуть на него (ru.wikipedia.org)
         * 5. нажать на кнопку "Лупа"
         * 6. в поисковую строку вбить "Джим Керри"
         * 7. нажать enter
         * 9. проверить, что актеру 64 года
         * */

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-search-engine-choice-screen");
        Configuration.browserCapabilities = options;


        Configuration.holdBrowserOpen = true;
        open("https://ya.ru/");
        $("#text").setValue("Википедия");
        $("[type=submit]").click();
        Selenide.sleep(5000);
        $("input[value='cancel']").click(com.codeborne.selenide.ClickOptions.usingJavaScript());
        $(".DistributionButtonClose").click(com.codeborne.selenide.ClickOptions.usingJavaScript());
        $(byText("ru.wikipedia.org")).click();
        switchTo().window(1);
        $("input[name='search']").setValue("Джим Керри").pressEnter();
        $("input[name='search']").shouldBe(visible, Duration.ofSeconds(10));
        String selector = "#mwAw > tbody > tr:nth-child(5) > td > span > span:nth-child(7)";

        $(selector)
                .shouldBe(Condition.visible)
                .shouldHave(Condition.text("(64 года)"));


    }
}