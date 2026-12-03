package com.automation.exercise.ui;

import com.automation.exercise.apis.UserManagementAPI;
import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.drivers.UITest;
import com.automation.exercise.pages.*;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.BaseTest;
import com.automation.exercise.utils.TimeManager;
import com.automation.exercise.utils.dataReader.JsonReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

@UITest
public class InvoiceTest extends BaseTest {


    String timeStamp = TimeManager.getTimeStamp();

    @Test
    public void registerNewAccount(){

        new UserManagementAPI().createUserAccount(
                        testData.getJsonReader("name"),
                        testData.getJsonReader("email")+ timeStamp +"@gmail.com",
                        testData.getJsonReader("password"),
                        testData.getJsonReader("titleMale"),
                        testData.getJsonReader("day"),
                        testData.getJsonReader("month"),
                        testData.getJsonReader("year"),
                        testData.getJsonReader("firstName"),
                        testData.getJsonReader("lastName"),
                        testData.getJsonReader("company"),
                        testData.getJsonReader("address1"),
                        testData.getJsonReader("address2"),
                        testData.getJsonReader("country"),
                        testData.getJsonReader("state"),
                        testData.getJsonReader("city"),
                        testData.getJsonReader("zipcode"),
                        testData.getJsonReader("mobileNumber")
                )
                .verifyUserCreatedSuccessfully();
    }



    @Test(dependsOnMethods = "registerNewAccount")
    public void loginToAccount(){
        // TODO: Use Cookies insted of using UI Login
        new LoginSignupPage(driver)
                .navigate()
                .enterLoginEmail(testData.getJsonReader("email")+ timeStamp+"@gmail.com")
                .enterLoginPassword(testData.getJsonReader("password"))
                .clickLoginButton()
                .navigationBar
                .verifyUserLabel(testData.getJsonReader("name"));

    }


    @Test(dependsOnMethods = {"loginToAccount","registerNewAccount"})
    public void addProductToCart(){

        new ProductsPage(driver)
                .navigate()
                .clickOnAddToCart(testData.getJsonReader("product.name"))
                .validateItemAddedLabel(testData.getJsonReader("messages.cartAdded"))
                .clickOnViewCart()
                .verifyProductDetailsOnCart(
                        testData.getJsonReader("product.name"),
                        testData.getJsonReader("product.price"),
                        testData.getJsonReader("product.quantity"),
                        testData.getJsonReader("product.total")
                );
    }



    @Test(dependsOnMethods = {"addProductToCart","loginToAccount","registerNewAccount"})
    public void checkoutTC() {
        new CartPage(driver)
                .clickOnCheckout()
                .verifyDeliveryAddress(
                        testData.getJsonReader("titleMale"),
                        testData.getJsonReader("firstName"),
                        testData.getJsonReader("LastName"),
                        testData.getJsonReader("companyName"),
                        testData.getJsonReader("address1"),
                        testData.getJsonReader("address2"),
                        testData.getJsonReader("city"),
                        testData.getJsonReader("state"),
                        testData.getJsonReader("zipcode"),
                        testData.getJsonReader("country"),
                        testData.getJsonReader("mobileNumber")

                ).verifyBillingAddress(
                        testData.getJsonReader("titleMale"),
                        testData.getJsonReader("firstName"),
                        testData.getJsonReader("LastName"),
                        testData.getJsonReader("companyName"),
                        testData.getJsonReader("address1"),
                        testData.getJsonReader("address2"),
                        testData.getJsonReader("city"),
                        testData.getJsonReader("state"),
                        testData.getJsonReader("zipcode"),
                        testData.getJsonReader("country"),
                        testData.getJsonReader("mobileNumber")
                );
    }


    // ===================================================================

    // Class Valid Test Case
    @Test(dependsOnMethods = {"addProductToCart","loginToAccount","registerNewAccount","checkoutTC"})
    public void paymentTestTC(){
        new CheckoutPage(driver)
                .clickOnPlaceOrder()
                .fillCardInfo(
                        testData.getJsonReader("cardName"),
                        testData.getJsonReader("cardNumber"),
                        testData.getJsonReader( "cardCVC"),
                        testData.getJsonReader( "exMonth"),
                        testData.getJsonReader( "exYear")
                )
                .verifyPaymentSuccessMessage(testData.getJsonReader("messages.paymentSuccess"));
    }


    @Test
    public void downloadInvoice(){

        new PaymentPage(driver)
                .clickOnDownloadInvoiceButton()
                .verifyDownloadFile(testData.getJsonReader("invoiceName"));
    }






    // Configuration
    @BeforeClass
    protected void preCondition() throws MalformedURLException, URISyntaxException {
        testData = new JsonReader("checkout-data");

        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
       // driver.browser().closeExtensionTab();
    }



    @BeforeMethod
    public void setUp(){


    }

    @AfterMethod
    public void tearDown(){
        // driver.quitDriver();
    }
}
