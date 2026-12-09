package ru.bulgakov.qa.pagesJimm;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class YandexMainPage {
    private final SelenideElement searchInput = $("#text");
    private final SelenideElement submitButton = $("[type=submit]");

    public YandexMainPage search(String query) {
   searchInput.setValue(query);

    return this;

}
    public YandexMainPage submit() {
        submitButton.click();
        return this;
    }
}
