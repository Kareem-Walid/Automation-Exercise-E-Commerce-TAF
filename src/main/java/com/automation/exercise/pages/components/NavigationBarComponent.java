package com.automation.exercise.pages.components;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.pages.*;
import com.automation.exercise.utils.dataReader.PropertyReader;
import com.automation.exercise.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationBarComponent {

    private GUIDriver driver;

    public NavigationBarComponent(GUIDriver driver) {
        this.driver = driver;
    }



    // Locators
    private final By HOME_BTN = By.xpath("//a[contains(.,'Home')]");
    private final By PRODUCTS_BTN = By.cssSelector("a[href='/products']");
    private final By CART_BTN = By.xpath("//a[.=' Cart']");
    private final By SIGNUP_LOGIN_BTN = By.cssSelector("a[href=\"/login\"]");
    private final By TESTCASES_BTN = By.xpath("//a[.=\" Test Cases\"]");
    private final By API_TESTING_BTN = By.xpath("//a[.=\" API Testing\"]");
    private final By VIDEO_TUTORIALS_BTN = By.xpath("//a[.=\" Video Tutorials\"]");
    private final By CONTACT_BTN = By.xpath("//a[.=\" Contact us\"]");
    private final By HOMEPAGE_LABEL =By.cssSelector("h1 > span");
    private final By USER_LABEL = By.xpath("//a[contains(.,'Logged in as')]");
    // TODO: add this locator after signup
    private final By LOGOUT_BTN = By.xpath("");




    // Actions
    @Step("Navigate to Home Page")
    public NavigationBarComponent navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseURL_Web"));
        return this;
    }

    @Step("Click on Home Button")
    public NavigationBarComponent clickHomeBTN(){
        driver.element().click(HOME_BTN);
        return this;
    }

    @Step("Click on Products Button")
    public ProductsPage clickProductsBTN(){
        driver.element().click(PRODUCTS_BTN);
        return new ProductsPage(driver);
    }

    @Step("Click on Cart Button")
    public CartPage clickCartBTN(){
        driver.element().click(CART_BTN);
        return new CartPage(driver);
    }

    @Step("Click on Logout Button")
    public LogoutPage clickLogoutBTN()
    {
        driver.element().click(LOGOUT_BTN);
        return new LogoutPage(driver);
    }

    @Step("Click on Signup Button")
    public LoginSignupPage clickSignupBTN(){
        driver.element().click(SIGNUP_LOGIN_BTN);
        return new LoginSignupPage(driver);
    }

    @Step("Click on TestCases Button")
    public TestCasesPage clickTestCasesBTN(){
        driver.element().click(TESTCASES_BTN);
        return new TestCasesPage(driver);
    }

    @Step("Click on APITesting Button")
    public APITestingPage clickAPITestingBTN(){
        driver.element().click(API_TESTING_BTN);
        return new APITestingPage(driver);
    }
    @Step("Click on VideoTutorial Button")
    public VideoTutorialPage clickVideoTutorialBTN(){
        driver.element().click(VIDEO_TUTORIALS_BTN);
        return new VideoTutorialPage(driver);
    }
    @Step("Click on Contact Button")
    public ContactPage clickContactBTN(){
        driver.element().click(CONTACT_BTN);
        return new ContactPage(driver);
    }

    // Validation
    @Step("Verify home Page Lable")
    public NavigationBarComponent verifyHomeLabel(){

        driver.verification().isElementVisible(HOMEPAGE_LABEL);
        return this;
    }


    @Step("Validate you are logged in")
    public NavigationBarComponent verifyUserLabel(){

        String actualName = driver.element().getText(USER_LABEL);
        LogsManager.info("Verify user name is " + actualName);
        driver.verification().Equals(actualName, "Logged in as " + PropertyReader.getProperty("name"), "Error in login" );
        return this;
    }

}

