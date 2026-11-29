package com.automation.exercise.pages;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignupPage {
    private GUIDriver driver;

    public SignupPage(GUIDriver driver) {
        this.driver = driver;
    }


    // Locators
    private final By NAME_INPUT = By.cssSelector("[data-qa=\"name\"]");
    private final By EMAIL_INPUT = By.cssSelector("[data-qa=\"email\"]");
    private final By PASSWORD_INPUT = By.cssSelector("[data-qa=\"password\"]");
    private final By DOB_DAY_SELECT = By.id("days");
    private final By DOB_MONTH_SELECT = By.id("months");
    private final By DOB_YEAR_SELECT = By.id("years");
    private final By NEWSLETTER_CHECKBOX = By.id("newsletter");
    private final By OFFERS_CHECKBOX = By.id("optin");
    private final By FIRST_NAME_INPUT = By.id("first_name");
    private final By LAST_NAME_INPUT = By.id("last_name");
    private final By COMPANY_INPUT = By.id("company");
    private final By ADDRESS1_INPUT = By.id("address1");
    private final By ADDRESS2_INPUT = By.id("address2");
    private final By COUNTRY_SELECT = By.id("country");
    private final By STATE_INPUT = By.id("state");
    private final By CITY_INPUT = By.id("city");
    private final By ZIPCODE_INPUT = By.id("zipcode");
    private final By MOBILE_NUMBER_INPUT = By.id("mobile_number");
    private final By CREATE_ACCOUNT_BTN = By.cssSelector("[data-qa=\"create-account\"]");
    private final By ACCOUNT_CREATED_LABEL = By.cssSelector("[data-qa=\"account-created\"]");
    private final By CONTINUE_BTN = By.cssSelector("[data-qa=\"continue-button\"]");




    // Actions

    @Step("Select title: {title}")
    private SignupPage selectTitle(String title) {
        // Dynamic Locator for title selection
        if (title.equalsIgnoreCase("Mr") || title.equalsIgnoreCase("Mrs")) {
            By titleLocator = By.xpath("//input[@value='" + title + "']");
            driver.element().click(titleLocator);
        }else{
            LogsManager.info("Invalid title provided: " + title + ". Please use 'Mr' or 'Mrs'.");
        }
        return this;
    }

    @Step("Fill Registration Form")
    public SignupPage fillRegistrationForm(String title,
                                           String password,
                                           String day,
                                           String month,
                                           String year,
                                           boolean newsletter,
                                           boolean offers,
                                           String firstName,
                                           String lastName,
                                           String company,
                                           String address1,
                                           String address2,
                                           String country,
                                           String state,
                                           String city,
                                           String zipcode,
                                           String mobileNumber) {

        selectTitle(title);
        driver.element().type(PASSWORD_INPUT, password);
        driver.element().SelectFromDropdown(DOB_DAY_SELECT, day);
        driver.element().SelectFromDropdown(DOB_MONTH_SELECT, month);
        driver.element().SelectFromDropdown(DOB_YEAR_SELECT, year);

        if (newsletter) {
            driver.element().click(NEWSLETTER_CHECKBOX);
        }

        if (offers) {
            driver.element().click(OFFERS_CHECKBOX);
        }
        driver.element().type(FIRST_NAME_INPUT, firstName);
        driver.element().type(LAST_NAME_INPUT, lastName);
        driver.element().type(COMPANY_INPUT, company);
        driver.element().type(ADDRESS1_INPUT, address1);
        driver.element().type(ADDRESS2_INPUT, address2);
        driver.element().SelectFromDropdown(COUNTRY_SELECT, country);
        driver.element().type(STATE_INPUT, state);
        driver.element().type(CITY_INPUT, city);
        driver.element().type(ZIPCODE_INPUT, zipcode);
        driver.element().type(MOBILE_NUMBER_INPUT, mobileNumber);
        return this;
    }

    @Step("Click on Create Account button")
    public SignupPage clickCreateAccountButton() {
        driver.element().click(CREATE_ACCOUNT_BTN);
        return this;
    }


    // Validation
    @Step("Verify account creation")
    public SignupPage verifyAccountCreation() {
        driver.verification().isElementVisible(ACCOUNT_CREATED_LABEL);
        return this;
    }

    @Step("Click on Continue button")
    private NavigationBarComponent clickContinueButton() {
        driver.element().click(CONTINUE_BTN);
        return new NavigationBarComponent(driver);
    }


}
