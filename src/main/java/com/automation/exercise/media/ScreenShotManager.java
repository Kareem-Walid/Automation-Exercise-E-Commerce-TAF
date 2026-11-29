package com.automation.exercise.media;

import com.automation.exercise.utils.TimeManager;
import com.automation.exercise.utils.logs.LogsManager;
import com.automation.exercise.utils.report.AllureAttachmentManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenShotManager {


    public static final String SCREENSHOTS_PATH= "test-output/screenshots/";

    // Take full page screenshot
    public static void takeFullPageScreenshot(WebDriver driver,String screenshotName) {
        try{
            File screenshotSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File screenshotFile = new File(SCREENSHOTS_PATH + screenshotName + "-"+ TimeManager.getTimeStamp() +".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);

            AllureAttachmentManager.attachScreenshot(screenshotName,screenshotFile.getAbsolutePath());
            LogsManager.info("Screenshot taken successfully");

        }catch (Exception e){

          LogsManager.error("Screenshot taken failure"+e.getMessage());
        }
    }

   private static void takeElementScreenshot(WebDriver driver,By elementSelector) {

        try{
            String ariaName = driver.findElement(elementSelector).getAriaRole();
            File screenshotSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File screenshotFile = new File(SCREENSHOTS_PATH + ariaName +"-"+ TimeManager.getTimeStamp() +".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);

            LogsManager.info("Screenshot taken successfully");

        }catch (Exception e){
            LogsManager.error("Screenshot taken failure"+e.getMessage());
        }
   }

}
