package com.automation.exercise.pages.components;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.pages.LoginSignupPage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class FooterBarComponent {


    private final GUIDriver driver;

    public FooterBarComponent(GUIDriver driver){
        this.driver = driver;
    }


    // Locators
    private final By SUBSCRIPTION_INPUT = By.id("susbscribe_email");
    private final By SUBSCRIPTION_BTN = By.id("subscribe");



    // Actions
    @Step("Enter subscription email: {email}")
    public FooterBarComponent enterSubscriptionEmail(String email) {
        driver.element().type(SUBSCRIPTION_INPUT, email);
        return this;
    }

    @Step("Click on subscription button")
    public FooterBarComponent clickSubscriptionButton() {
        driver.element().click(SUBSCRIPTION_BTN);
        return this;
    }
}
