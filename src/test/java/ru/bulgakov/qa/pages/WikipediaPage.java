package ru.bulgakov.qa.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class WikipediaPage {
    private final SelenideElement searchInput = $("input[name='search']");
    private final SelenideElement infobox = $(".infobox");

    public WikipediaPage searchFor(String query) {
        searchInput.setValue(query).pressEnter();

        return this;
    }

    public WikipediaPage verifyAge(String expectedAge) {
        infobox.shouldHave(Condition.partialText(expectedAge));
        return this;
    }
}