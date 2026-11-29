package com.automation.exercise.pages;

import com.automation.exercise.drivers.GUIDriver;
import org.openqa.selenium.By;

public class PaymentPage {

    private GUIDriver driver;

    public PaymentPage(GUIDriver driver){
        this.driver = driver;
    }


    //Variables
    private final String PAYMENT_END_POINT = "/payment";

    // Locators
    private final By NAME_ON_CARD = By.name("name_on_card");
    private final By CARD_NUMBER = By.name("card_number");
    private final By CVC = By.name("cvc");
    private final By EXPIRY_MONTH = By.name("expiry_month");
    private final By EXPIRY_YEAR = By.name("expiry-year");
    private final By PAY_CONFIRM_BTN = By.id("submit");
    private final By ORDER_PLACED    = By.xpath("//div /h2 [contains(@class,'title text-center')]");
    private final By DOWNLOAD_BTN    = By.xpath("//a [contains(@class,'btn btn-default check_out')]");

    // Actions
    public PaymentPage fillCardInfo(String nameOnCard,String cardNumber,
                                    String cardCVC,String cardExpMonth,String cardExpYear){

        driver.element().type(this.NAME_ON_CARD, nameOnCard)
                .type(this.CARD_NUMBER, cardNumber)
                .type(this.CVC, cardCVC)
                .type(this.EXPIRY_MONTH, cardExpMonth)
                .type(this.EXPIRY_YEAR, cardExpYear)
                .click(PAY_CONFIRM_BTN);

        return this;
    }


    public PaymentPage clickOnDownloadInvoiceButton(){
        driver.element().click(DOWNLOAD_BTN);
        return this;
    }



    //validations

    public PaymentPage verifyPaymentSuccessMessage(String expectedMessage){
        driver.verification().Equals(driver.element().getText(ORDER_PLACED), expectedMessage,"Payment success message");
        return this;
    }

    public PaymentPage verifyDownloadFile(String invoiceName){
        driver.verification().assertFileExists(invoiceName,"File is not existed");
        return this;
    }




    // Validation




}
