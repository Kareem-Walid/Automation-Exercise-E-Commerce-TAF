package com.automation.exercise.utils.actions;

import com.automation.exercise.utils.WaitManager;
import com.automation.exercise.utils.logs.LogsManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ElementActions {


    private final WebDriver driver;
    private final WaitManager waitManager;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }



    //Clicking
    public ElementActions click(By locator) {
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElement(locator);
                        Point initialLocation = element.getLocation();
                        Point finalLocation = element.getLocation();
                        if (! initialLocation.equals(finalLocation))
                        {
                            return false;
                        }
                        element.click();
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
        return this;
    }


    //Typing
    public ElementActions type(By locator, String text) {
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElement(locator);
                        element.clear();
                        element.sendKeys(text);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
        return this;
    }


    //Getting text
    public String getText(By locator) {
        return waitManager.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                scrollToElement(locator);
                String msg = element.getText();
                if (msg.isEmpty()) {
                    msg = element.getAttribute("textContent");
                }
                return (msg != null && !msg.isBlank()) ? msg.trim() : null;
            } catch (Exception e) {
                LogsManager.info("getText failed: " + e);
                return null;
            }
        });
    }

    public ElementActions uploadFile(By locator, String filePath) {
        String fileAbsolutePath = System.getProperty("user.dir") + File.separator + filePath;
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElement(locator);
                        element.sendKeys(fileAbsolutePath);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );

        return this;
    }

    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    public void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior:'auto', block:'center', inline:'center'});",
                element);
    }






    // DropDown Selection
    public ElementActions SelectFromDropdown(By locator, String value) {
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElement(locator);
                        Select select = new Select(element);
                        select.selectByVisibleText(value);
                        LogsManager.info("Selected value: " + value + " from dropdown.");
                        return true;
                    } catch (Exception e) {
                        LogsManager.error("Failed to select value: " + value + " from dropdown.");
                        return false;
                    }
                }
        );
        return this;
    }

    // Hover on Element
    public ElementActions hover(By locator) {
        waitManager.fluentWait().until(d ->
        {
            try{
                WebElement element = d.findElement(locator);
                new Actions(d).moveToElement(element).perform();
                LogsManager.info("Hovered over element: " + locator);
                return true;
            }catch (Exception e){
                return false;
            }
        }
        );
        return this;
    }


    public List<String> getTextOfAll(By locator) {
        return waitManager.fluentWait().until(d -> {
            List<WebElement> elements = d.findElements(locator);
            if (elements.isEmpty()) return null;
            List<String> texts = new ArrayList<>();
            for (WebElement e : elements) {
                texts.add(e.getAttribute("textContent").trim());
            }
            return texts;
        });
    }


}
