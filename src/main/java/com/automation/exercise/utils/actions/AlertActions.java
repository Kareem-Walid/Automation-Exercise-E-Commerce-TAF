package com.automation.exercise.utils.actions;

import com.automation.exercise.utils.WaitManager;
import com.automation.exercise.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;

public class AlertActions {


    private final WebDriver driver;
    private final WaitManager waitManager;


    public AlertActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }


    /*--- Accept Alert ----- */
    public void acceptAlert() {

        waitManager.fluentWait().until(d->
                {
                    try{
                        d.switchTo().alert().accept();
                        return true;

                    }catch (Exception e){
                        LogsManager.error("Failed to accept alert: ",e.getMessage());
                        return false;
                    }
                });
    }


    /*--- Dismiss Alert ----- */
    public void dismissAlert() {

        waitManager.fluentWait().until(d->
        {
            try{
                d.switchTo().alert().dismiss();
                return true;

            }catch (Exception e){
                LogsManager.error("Failed to Dismiss alert: ",e.getMessage());
                return false;
            }
        });
    }


    /*--- Get Alert Test ----- */
    public String getAlertText() {

        return waitManager.fluentWait().until(d->
        {
            try{
                String alertText = d.switchTo().alert().getText();
                return !alertText.isEmpty() ? alertText:null;

            }catch (Exception e){
                LogsManager.error("Failed to get alert text: ",e.getMessage());
                return null;
            }
        });
    }


    /*--- Send Alert Test ----- */
    public void sendAlertText(String alertText) {

       waitManager.fluentWait().until(d->
        {
            try{
                d.switchTo().alert().sendKeys(alertText);
                return true;

            }catch (Exception e){
                LogsManager.error("Failed to send alert text: ",e.getMessage());
                return false;
            }
        });
    }






}
