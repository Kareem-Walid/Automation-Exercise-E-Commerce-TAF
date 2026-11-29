package com.automation.exercise.api;

import com.automation.exercise.apis.UserManagementAPI;
import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.BaseTest;
import com.automation.exercise.utils.TimeManager;
import com.automation.exercise.utils.dataReader.JsonReader;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

public class RegisterTestAPI extends BaseTest {


    String timeStamp = TimeManager.getTimeStamp();


    @Test
    public void registerNewAccount(){

        new UserManagementAPI().createUserAccount(
                        testData.getJsonReader("name"),
                        testData.getJsonReader("email")+ timeStamp +"@gmail.com",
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
    }





    // Configuration
    @BeforeClass
    protected void preCondition() throws MalformedURLException, URISyntaxException {
        testData = new JsonReader("register-data");

        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
        driver.browser().closeExtensionTab("PordaAI");
    }


}
