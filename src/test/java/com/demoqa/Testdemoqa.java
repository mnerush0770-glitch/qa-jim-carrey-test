package com.demoqa;

import com.codeborne.selenide.Configuration;
import com.demoqa.pages.RegistrationPage;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selenide.open;

public class Testdemoqa {

    @Test
    void registrationForm() {
        Configuration.browser = "chrome";
        open("https://demoqa.com/automation-practice-form");
        new RegistrationPage()
                .setFirstName("Мария")
                .setLastName("Иванова")
                .setEmail("MIvanova@mail.ru")
                .selectgender()
                .setNumber("8918918918")
                .submit()
                .shouldShowModalWindow()
                .shouldHaveData("Мария Иванова",
                        "MIvanova@mail.ru", "Female",
                        "8918918918");
    }
}


