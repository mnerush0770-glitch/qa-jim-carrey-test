package ru.bulgakov.qa.pagesJimm;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class WikipediaPage {
    private final SelenideElement searchInput = $("input[name='search']");
    private final SelenideElement actorAgeSpan = $("infobox");


    public WikipediaPage searchFor(String query) {
        searchInput.setValue(query).pressEnter();

        return this;
    }

    public WikipediaPage verifyAge(String expectedAge) {
        actorAgeSpan.shouldHave(Condition.text(expectedAge));
        return this;
    }
}