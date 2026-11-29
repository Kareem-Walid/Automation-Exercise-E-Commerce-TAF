package com.automation.exercise;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.drivers.WebDriverProvider;
import com.automation.exercise.utils.dataReader.JsonReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;


@Listeners(com.automation.exercise.listeners.TestNGListeners.class)
public class BaseTest implements WebDriverProvider {


    protected GUIDriver driver;
    protected JsonReader testData;





    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
}
