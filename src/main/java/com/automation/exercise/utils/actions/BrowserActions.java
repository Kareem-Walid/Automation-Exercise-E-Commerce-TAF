package com.automation.exercise.utils.actions;

import com.automation.exercise.utils.WaitManager;
import com.automation.exercise.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;

public class BrowserActions {

    private final WebDriver driver;
    private final WaitManager waitManager;

    public BrowserActions(WebDriver driver) {

        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    public void maximizeWindow() {

        driver.manage().window().maximize();
    }

    public String getCurrentUrl() {

        String url = driver.getCurrentUrl();
        LogsManager.info("Current URL: " + url);
        return url;
    }

    public String getTitle() {

        return driver.getTitle();
    }

    public void quit() {

        driver.quit();
    }

    public void navigateTo(String url) {

        driver.get(url);
        LogsManager.info("Navigated to: " + url);
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void closeCurrentWindow() {
        driver.close();
    }


    public void closeExtensionTab(String keyword) {
        String currentWindowHandle = driver.getWindowHandle();
        waitManager.fluentWait().until(
                d ->
                {
                    return d.getWindowHandles().size() > 1; //wait until extension tab is opened
                }
        );

        for (String windowHandle : driver.getWindowHandles()) //extension tab is opened
        {
            if (!windowHandle.equals(currentWindowHandle))
                driver.switchTo().window(windowHandle).close(); //close the extension tab
        }

        driver.switchTo().window(currentWindowHandle); //switch back to the main window
        LogsManager.info("Extension tab closed");
    }


    public void closeAllTabsExceptCurrent() {
        String original = driver.getWindowHandle();

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(original)) {
                driver.switchTo().window(handle);
                driver.close();
            }
        }
        driver.switchTo().window(original);
    }

    }

