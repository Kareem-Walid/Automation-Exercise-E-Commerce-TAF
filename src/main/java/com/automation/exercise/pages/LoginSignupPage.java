package com.automation.exercise.pages;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginSignupPage {

    public NavigationBarComponent navigationBar;
    private GUIDriver driver;
    private final String LOGIN_URL = PropertyReader.getProperty("baseURL_Web") + "/login";

    public LoginSignupPage(GUIDriver driver) {

        this.driver = driver;
        navigationBar = new NavigationBarComponent(driver);
    }


    // Locators
    private final By EMAIL_LOGIN = By.cssSelector("[data-qa=\"login-email\"]");
    private final By PASSWORD_LOGIN = By.cssSelector("[data-qa=\"login-password\"]");
    private final By LOGIN_BTN = By.cssSelector("[data-qa=\"login-button\"]");
    private final By LOGIN_LABEL = By.cssSelector(".login-form > h2");
    private final By LOGIN_ERROR = By.cssSelector(".login-form p");

    private final By NAME_SIGNUP = By.cssSelector("[data-qa=\"signup-name\"]");
    private final By EMAIL_SIGNUP = By.cssSelector("[data-qa=\"signup-email\"]");
    private final By SIGNUP_BTN = By.cssSelector("[data-qa=\"signup-button\"]");
    private final By SIGNUP_ERROR = By.cssSelector(".signup-form p");


    private final By SUBSCRIPTION_INPUT = By.id("susbscribe_email");
    private final By SUBSCRIPTION_BTN = By.id("subscribe");

    // Actions

    @Step("Navigate to Signup Page")
    public LoginSignupPage navigateToSignupPage() {
        driver.browser().navigateTo(LOGIN_URL);
        return this;
    }


    @Step("Enter login email: {email}")
    public LoginSignupPage enterLoginEmail(String email) {
        driver.element().type(EMAIL_LOGIN, email);
        return this;
    }

    @Step("Enter login password: {password}")
    public LoginSignupPage enterLoginPassword(String password) {
        driver.element().type(PASSWORD_LOGIN, password);
        return this;
    }

    @Step("Click on login button")
    public LoginSignupPage clickLoginButton() {
        driver.element().click(LOGIN_BTN);
        return this;
    }

    @Step("Enter signup name: {name}")
    public LoginSignupPage enterSignupName(String name) {
        driver.element().type(NAME_SIGNUP, name);
        return this;
    }

    @Step("Enter signup email: {email}")
    public LoginSignupPage enterSignupEmail(String email) {
        driver.element().type(EMAIL_SIGNUP, email);
        return this;
    }

    @Step("Click on signup button")
    public LoginSignupPage clickSignupButton() {
        driver.element().click(SIGNUP_BTN);
        return this;
    }

    @Step("Enter subscription email: {email}")
    public LoginSignupPage enterSubscriptionEmail(String email) {
        driver.element().type(SUBSCRIPTION_INPUT, email);
        return this;
    }

    @Step("Click on subscription button")
    public LoginSignupPage clickSubscriptionButton() {
        driver.element().click(SUBSCRIPTION_BTN);
        return this;
    }


    // Validation

    @Step("Get login label text")
    public LoginSignupPage verifyLoginSignupPage() {
        driver.verification().isElementVisible(LOGIN_LABEL);
        return this;
    }


    @Step("Get login error message")
    public LoginSignupPage getLoginErrorMessage(String errorExpected) {
        String errorActual = driver.element().getText(LOGIN_ERROR);
        driver.verification().Equals(errorActual, errorExpected, "Login error message does not match");
        return this;
    }

    @Step("Get signup error message {errorExpected}")
    public LoginSignupPage getSignupErrorMessage(String errorExpected) {
        String errorActual = driver.element().getText(SIGNUP_ERROR);
        driver.verification().Equals(errorActual, errorExpected, "Signup error message does not match");
        return this;

    }



}
