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
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


@UITest
public class RegisterTest extends BaseTest {

    String timeStamp = TimeManager.getTimeStamp();
    // Tests
    @Test(alwaysRun = false)
    public void validSignupTC(){

        new LoginSignupPage(driver)
                .navigateToSignupPage()
                .verifyLoginSignupPage();


        new LoginSignupPage(driver)
                .enterSignupName(testData.getJsonReader("name"))
                .enterSignupEmail(testData.getJsonReader("email")+timeStamp+"@gmail.com")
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
                .deleteUserAccount(testData.getJsonReader("email")+ timeStamp+"@gmail.com"
                        ,testData.getJsonReader("password"))
                .verifyUserdeletedSuccessfully();
    }


    @Test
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
                .navigateToSignupPage()
                .enterSignupName(testData.getJsonReader("name"))
                .enterSignupEmail(testData.getJsonReader("email")+ timeStamp +"@gmail.com")
                .clickSignupButton()
                .getSignupErrorMessage(testData.getJsonReader("messages.error"));

        new UserManagementAPI()
                .deleteUserAccount(testData.getJsonReader("email")+ timeStamp+"@gmail.com"
                        ,testData.getJsonReader("password"))
                .verifyUserdeletedSuccessfully();

     }






    // Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("register-data");
    }


    @BeforeMethod
    public void setUp(){
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
        driver.browser().closeExtensionTab("PordaAI");

    }

    @AfterMethod
    public void tearDown(){
        // driver.quitDriver();
    }
}
