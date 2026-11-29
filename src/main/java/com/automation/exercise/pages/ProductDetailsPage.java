package com.automation.exercise.pages;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.utils.dataReader.PropertyReader;
import org.openqa.selenium.By;

public class ProductDetailsPage {


    private final GUIDriver driver;

    public ProductDetailsPage(GUIDriver driver) {
        this.driver = driver;
    }

    // Variable
    private String productDetailsEndpoint = "/product-details/1";

    // Locator
    private final By PRODUCT_NAME = By.xpath("//div [@class = 'product-information'] //h2");
    private final By PRODUCT_PRICE = By.cssSelector("div >span > span");
    private final By ADD_TO_CART_BTN = By.cssSelector("[type=\"button\"]");
    private final By QUANTITY = By.id("quantity");

    private final By UR_NAME    = By.id("name");
    private final By UR_EMAIL   = By.id("email");
    private final By UR_REVIEW  = By.id("review");
    private final By SUBMIT_BTN = By.id("button-review");
    private final By REVIEW_MSG = By.cssSelector("#review-section span");


    // Actions

    public ProductDetailsPage navigate()
    {
        driver.browser().navigateTo(PropertyReader.getProperty("baseURL_Web")+productDetailsEndpoint);
        return this;
    }

    public ProductDetailsPage addReview(String name, String email, String review)
    {
        driver.element().type(UR_NAME,name)
                .type(UR_EMAIL,email)
                .type(UR_REVIEW,review)
                .click(SUBMIT_BTN);
        return this;
    }


    // Validation
    public ProductDetailsPage verifyProductDetails(String productName,String productPrice)
    {
        String actualProductName  = driver.element().getText(this.PRODUCT_NAME);
        String actualProductPrice = driver.element().getText(this.PRODUCT_PRICE);
        driver.validation().Equals(actualProductName,productName,"Product Name verification Failed");
        driver.validation().Equals(actualProductPrice,productPrice,"Product Price verification Failed");
        return this;
    }

    public ProductDetailsPage verifyReviewMSG(String msg)
    {

        String actualMSG = driver.element().getText(this.REVIEW_MSG);
        driver.validation().Equals(actualMSG,msg,"Review Message verification Failed");
        return this;
    }


}
