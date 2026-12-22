package com.demoqa.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;


public class RegistrationPage {
    private final SelenideElement firstName = $("#firstName");
    private final SelenideElement lastName = $("#lastName");
    private final SelenideElement userEmail = $("#userEmail");
    private final SelenideElement gender = $("#gender-radio-2");
    private final SelenideElement userNumber = $("#userNumber").setValue("8918918918");
    private final SelenideElement submitButton = $("#submit");
    private final SelenideElement modalContent = $(".modal-content");
    private final SelenideElement modalTitle = $("#example-modal-sizes-title-lg");

    public RegistrationPage openPage() {
        open("https://demoqa.com/automation-practice-form");

        return this;
    }
    public RegistrationPage setFirstName(String value) {
        firstName.setValue(value);

        return this;
    }
    public RegistrationPage setLastName(String value){
        lastName.setValue(value);

        return this;

    }
    public RegistrationPage setEmail(String value) {
        userEmail.setValue(value);

        return this;
    }
    public RegistrationPage selectgender() {
        gender.click();
        return this;
    }
    public RegistrationPage setNumber(String value) {
        userNumber.setValue(value);
        return this;
    }
    public RegistrationPage submit() {
        submitButton.click(com.codeborne.selenide.ClickOptions.usingJavaScript());
        return this;
    }
    public RegistrationPage shouldShowModalWindow() {
        modalContent.shouldBe(visible);
        modalTitle.shouldHave(text("Thanks for submitting the form"));
        return this;
    }
    public RegistrationPage shouldHaveData(String fullName, String email, String gender, String phone) {
        modalContent.shouldHave(
                text(fullName),
                text(email),
                text(gender),
                text(phone)
        );
        return this;
    }

}
