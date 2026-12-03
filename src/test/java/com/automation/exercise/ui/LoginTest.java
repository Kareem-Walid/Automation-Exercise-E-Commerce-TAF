package com.automation.exercise.ui;

import com.automation.exercise.apis.UserManagementAPI;
import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.drivers.UITest;
import com.automation.exercise.pages.LoginSignupPage;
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
@Story("Login Test")
@Owner("Kareem")
@UITest
public class LoginTest extends BaseTest {

    String timeStamp = TimeManager.getTimeStamp();


    @Test(description = "Login with valid data", groups = {"regression"})
    @Description("Login to the account with valid data ")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("LT-TC-01")
    @TestType("Positive")
    public void validLoginTC(){
        // Pre-Condition: Create new account
        new UserManagementAPI().createUserAccount(
                        testData.getJsonReader("name"),
                        testData.getJsonReader("email") + timeStamp + "@gmail.com",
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
                .enterLoginEmail(testData.getJsonReader("email")+ timeStamp+"@gmail.com")
                .enterLoginPassword(testData.getJsonReader("password"))
                .clickLoginButton()
                .navigationBar
                .verifyUserLabel(testData.getJsonReader("name"));


        new UserManagementAPI()
                .deleteUserAccount(testData.getJsonReader("email")+ timeStamp+"@gmail.com"
                        ,testData.getJsonReader("password"))
                .verifyUserdeletedSuccessfully();
    }




    @Test(description = "Show validation error when Login with empty email", groups = {"regression"})
    @Description("Leave email empty, click login, " + "verify browser validation message appears and user stays on login page")
    @Severity(SeverityLevel.NORMAL)
    @TmsLink("LT-TC-02")
    @TestType("Negative")
    public void verifyLoginWithEmptyEmailTC() {

        new LoginSignupPage(driver)
                .navigate()
                .enterLoginPassword(testData.getJsonReader("password"))
                .clickLoginButton();


        String msg = new LoginSignupPage(driver).getFieldValidationMessage();
        Assert.assertFalse(msg.isEmpty(), "Validation message should appear");

        Assert.assertTrue(driver.browser().getCurrentUrl().contains("/login"));
    }





    // ==================================================================================
    // Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("login-data");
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
