package com.automation.exercise.utils.actions;

import com.automation.exercise.utils.WaitManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FrameActions {

    private final WebDriver driver;
    private final WaitManager waitManager;



    public FrameActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }



    /** Switch by index */
    public void switchToFrameByIndex(int index){
        waitManager.fluentWait().until(d->
        {
            try{
                d.switchTo().frame(index);
                return true;

            }catch (Exception e){
                return false;
            }
        });
    }


    /** Switch by name or id  */
    public void switchToFrameByNameOrID(String nameOrID){
        waitManager.fluentWait().until(d->
        {
            try{
                d.switchTo().frame(nameOrID);
                return true;

            }catch (Exception e){
                return false;
            }
        });
    }


    /** Switch by WebElement */
    public void switchToFrameByElement(By frameElement){

        waitManager.fluentWait().until(d->
        {
            try{
                d.switchTo().frame(d.findElement(frameElement));
                return true;

            }catch (Exception e){
                return false;
            }
        });
    }


    /** Switch back to default content */
    public void switchToDefaultContent(){
        waitManager.fluentWait().until(d->
        {
            try{
                d.switchTo().defaultContent();
                return true;

            }catch (Exception e){
                return false;
            }
        });
    }



}
