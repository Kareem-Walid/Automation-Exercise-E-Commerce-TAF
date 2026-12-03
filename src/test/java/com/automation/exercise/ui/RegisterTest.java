package com.automation.exercise.ui;

import com.automation.exercise.apis.UserManagementAPI;
import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.drivers.UITest;
import com.automation.exercise.pages.LoginSignupPage;
import com.automation.exercise.pages.SignupPage;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.BaseTest;
import com.automation.exercise.utils.TimeManager;
import com.automation.exercise.utils.dataReader.JsonReader;
import com.automation.exercise.utils.report.TestType;
import io.qameta.allure.*;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;




@Epic("Automation Exercise")
@Feature("UI User Management")
@Story("Register Test")
@Owner("Kareem")
@UITest

public class RegisterTest extends BaseTest {

    String timeStamp = TimeManager.getTimeStamp();


    @Test(description = "Register a new user with valid data", groups = {"smoke", "regression"})
    @Description("Verify that a new user can sign up successfully and see 'Account Created' + Delete Account ")
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("RT-TC-01")
    @Issue("12")
    @TestType("Positive")

    public void validSignupTC() {

        new LoginSignupPage(driver)
                .navigate()
                .verifyLoginSignupPage();

        new LoginSignupPage(driver)
                .enterSignupName(testData.getJsonReader("name"))
                .enterSignupEmail(testData.getJsonReader("email") + timeStamp + "@gmail.com")
                .clickSignupButton();

        new SignupPage(driver)
                .fillRegistrationForm(
                        testData.getJsonReader("titleMale"),
                        testData.getJsonReader("password"),
                        testData.getJsonReader("day"),
                        testData.getJsonReader("month"),
                        testData.getJsonReader("year"),
                        true,
                        true,
                        testData.getJsonReader("firstName"),
                        testData.getJsonReader("lastName"),
                        testData.getJsonReader("company"),
                        testData.getJsonReader("address1"),
                        testData.getJsonReader("address2"),
                        testData.getJsonReader("country"),
                        testData.getJsonReader("state"),
                        testData.getJsonReader("city"),
                        testData.getJsonReader("zipcode"),
                        testData.getJsonReader("mobileNumber")
                )
                .clickCreateAccountButton()
                .verifyAccountCreation();


        new UserManagementAPI()
                .deleteUserAccount(testData.getJsonReader("email") + timeStamp + "@gmail.com"
                        , testData.getJsonReader("password"))
                .verifyUserdeletedSuccessfully();
    }


    @Test(description = "Show error when registering with an existing email", groups = {"regression"})
    @Description("Create an account via API, then try to sign up with the same email from UI "
            + "and verify the 'Email Address already exist!' error message appears")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("RT-TC-02")
    @TestType("Negative")
    public void verifyErrorMsgWhenCreateRegisteredAccountTC(){
        // precondition: create an account using API
        new UserManagementAPI().createUserAccount(
                testData.getJsonReader("name"),
                testData.getJsonReader("email")+ timeStamp+"@gmail.com",
                testData.getJsonReader("password"),
                testData.getJsonReader("titleMale"),
                testData.getJsonReader("day"),
                testData.getJsonReader("month"),
                testData.getJsonReader("year"),
                testData.getJsonReader("firstName"),
                testData.getJsonReader("lastName"),
                testData.getJsonReader("company"),
                testData.getJsonReader("address1"),
                testData.getJsonReader("address2"),
                testData.getJsonReader("country"),
                testData.getJsonReader("state"),
                testData.getJsonReader("city"),
                testData.getJsonReader("zipcode"),
                testData.getJsonReader("mobileNumber")
        )
        .verifyUserCreatedSuccessfully();

        new LoginSignupPage(driver)
                .navigate()
                .enterSignupName(testData.getJsonReader("name"))
                .enterSignupEmail(testData.getJsonReader("email")+ timeStamp +"@gmail.com")
                .clickSignupButton()
                .getSignupErrorMessage(testData.getJsonReader("messages.error"));

        new UserManagementAPI()
                .deleteUserAccount(testData.getJsonReader("email")+ timeStamp+"@gmail.com"
                        ,testData.getJsonReader("password"))
                .verifyUserdeletedSuccessfully();

     }


    @Test(description = "Show validation error when signing up with empty name", groups = {"regression"})
    @Description("Leave Name empty, enter email, click Signup, " + "verify browser validation message appears and user stays on login page")
    @Severity(SeverityLevel.NORMAL)
    @TmsLink("RT-TC-03")
    @TestType("Negative")
    public void verifySignupWithEmptyNameTC() {

        new LoginSignupPage(driver)
                .navigate()
                .enterSignupEmail(testData.getJsonReader("email")+ timeStamp +"@gmail.com")
                .clickSignupButton();


        String msg = new LoginSignupPage(driver).getFieldValidationMessage();
        Assert.assertFalse(msg.isEmpty(), "Validation message should appear");

        Assert.assertTrue(driver.browser().getCurrentUrl().contains("/login"));
    }






    // ==================================================================================
    // Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("Register-Data");
    }


    @BeforeMethod
    public void setUp(){
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
        //driver.browser().closeExtensionTab();

    }

    @AfterMethod
    public void tearDown(){
        driver.quitDriver();
    }
}
