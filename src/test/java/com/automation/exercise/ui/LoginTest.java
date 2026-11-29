package com.automation.exercise.ui;

import com.automation.exercise.apis.UserManagementAPI;
import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.drivers.UITest;
import com.automation.exercise.pages.LoginSignupPage;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.BaseTest;
import com.automation.exercise.utils.TimeManager;
import com.automation.exercise.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


@Epic("Automation Exercise")
@Feature("UI User Management")
// @Stroy("Login Test")
@Owner("Kareem")
@UITest
public class LoginTest extends BaseTest {

    String timeStamp = TimeManager.getTimeStamp();


    @Description("Verify that user can login successfully with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void validLoginTC(){
       // Pre-Condition: Create new account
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
                .enterLoginEmail(testData.getJsonReader("email")+ timeStamp+"@gmail.com")
                .enterLoginPassword(testData.getJsonReader("password"))
                .clickLoginButton()
                .navigationBar
                .verifyUserLabel();

        new UserManagementAPI()
                .deleteUserAccount(testData.getJsonReader("email")+ timeStamp+"@gmail.com"
                        ,testData.getJsonReader("password"))
                .verifyUserdeletedSuccessfully();
    }




    // Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("login-data");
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
