package com.automation.exercise.pages;

import com.automation.exercise.drivers.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CartPage {
    private final GUIDriver driver;


    public CartPage(GUIDriver driver) {
        this.driver= driver;
    }


    // Variable
    private final String cartEndpoint ="/view_cart";

    // Locators
    private final By CHECK_OUT_BTN =By.xpath("//div/a[contains(@class,'check_out')]");


    // Dynamic Locator
    private By getProductName (String productName) {

        return By.xpath("(//a[contains(.,'" + productName + "')])[1]");
    }

    private By getProductPrice (String productName) {

        return By.xpath("(//h4 /a[contains(.,'"+productName+"')] //following::td[@class='cart_price'] /p)[1]");
    }

    private By getProductQuantity (String productName) {

        return By.xpath("(//h4 /a[contains(.,'"+productName+"')] //following::td[@class='cart_quantity'] //button)[1]");
    }

    private By getProductTotalPrice (String productName) {

        return By.xpath("(//h4 /a[contains(.,'"+productName+"')] //following::td[@class='cart_total'] //p)[1]");
    }

    private By removeProductDL(String productName) {

        return By.xpath("(//h4 /a[contains(.,'"+productName+"')] //following::td[@class='cart_delete'] //a)[1]");
    }


    // Actions
    @Step("Navigate to Cart Page")
    public CartPage navigate(){
        //driver.browser().navigateTo(PropertyReader.getProperty("baseURL_Web")+cartEndpoint);
        return this;
    }

    public CheckoutPage clickOnCheckout(){
        driver.element().click(CHECK_OUT_BTN);
        return new CheckoutPage(driver);
    }

    public CartPage removeProduct(String productName){
        driver.element().click(removeProductDL(productName));
        return this;
    }


    // Validate
    public CartPage verifyProductDetailsOnCart(String expectedProductName,
                                               String expectedProductPrice,
                                               String expectedProductQuantity,
                                               String expectedProductTotalPrice){

        String actualProductName       = driver.element().getText(getProductName(expectedProductName));
        String actualProductPrice      = driver.element().getText(getProductPrice(expectedProductPrice));
        String actualProductQuantity   = driver.element().getText(getProductQuantity(expectedProductQuantity));
        String actualProductTotalPrice = driver.element().getText(getProductTotalPrice(expectedProductTotalPrice));

        driver.validation().Equals(actualProductName,expectedProductName,"Product Name isn't matched")
                           .Equals(actualProductPrice,expectedProductPrice,"Product Price isn't matched")
                           .Equals(actualProductQuantity,expectedProductQuantity,"Product Quantity isn't matched")
                           .Equals(actualProductTotalPrice,expectedProductTotalPrice,"Total Price isn't matched");
        return this;

    }


}
