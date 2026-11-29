package com.automation.exercise.drivers;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import com.automation.exercise.utils.actions.AlertActions;
import com.automation.exercise.utils.actions.BrowserActions;
import com.automation.exercise.utils.actions.ElementActions;
import com.automation.exercise.utils.actions.FrameActions;
import com.automation.exercise.utils.dataReader.PropertyReader;
import com.automation.exercise.utils.logs.LogsManager;
import com.automation.exercise.validation.Validation;
import com.automation.exercise.validation.Verification;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class GUIDriver {


    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();


    public GUIDriver() {
        final String browser =  PropertyReader.getProperty("BROWSER_TYPE");
        LogsManager.info("Browser Type : " + browser);
        Browsers browserType = Browsers.valueOf(browser.toUpperCase());
        LogsManager.info("Starting Driver for browser: ", browserType.toString());

        AbstractDriver abstractDriver = browserType.createDriverFactory();
        WebDriver driver;
        try {
            driver = ThreadGuard.protect(abstractDriver.createDriver());
        } catch (URISyntaxException | MalformedURLException e) {
            throw new RuntimeException("Failed to create driver", e);
        }
        driverThreadLocal.set(driver);
    }




    // ----------------------------------------------------
    // Implement Facade Design Pattern
    // ----------------------------------------------------

    public ElementActions element()
    {
        return new ElementActions(get());
    }

    public BrowserActions browser()
    {
        return new BrowserActions(get());
    }

    public FrameActions frame(){
        return new FrameActions(get());
    }

    public AlertActions alert(){
        return new AlertActions(get());
    }


    public Validation validation(){
        return new Validation(get());
    }

    public Verification verification(){
        return new Verification(get());
    }


    public WebDriver get() {
        return driverThreadLocal.get();
    }

    public void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }
}
