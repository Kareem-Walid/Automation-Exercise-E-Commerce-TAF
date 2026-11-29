package com.automation.exercise.validation;

import org.testng.Assert;
import org.openqa.selenium.WebDriver;

// Hard Assertion
public class Verification extends BaseAssertion {



    public Verification(WebDriver driver) {
        super(driver);
    }

    public Verification() {

    }



    @Override
    protected void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition,message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition,message);
    }

    @Override
    protected void assertEquals(String actual,String expected, String message) {
        Assert.assertEquals(actual,expected,message);

    }


}

