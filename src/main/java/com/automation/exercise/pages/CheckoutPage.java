package com.automation.exercise.pages;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.utils.dataReader.PropertyReader;
import org.openqa.selenium.By;

public class CheckoutPage {

    private final GUIDriver driver;
    private final String checkoutEndpoint = "/checkout";

    public CheckoutPage(GUIDriver driver){
        this.driver = driver;
    }


    // Locator
    // delivery address
    private final By NAME_DELIVERY            = By.xpath("//ul [@id='address_delivery']/li[@class='address_firstname address_lastname']");
    private final By COMPANY_DELIVERY         = By.xpath("(//ul [@id='address_delivery']/li[@class='address_address1 address_address2'])[1]");
    private final By ADDRESS_1_DELIVERY       = By.xpath("(//ul [@id='address_delivery']/li[@class='address_address1 address_address2'])[2]");
    private final By ADDRESS_2_DELIVERY       = By.xpath("(//ul [@id='address_delivery']/li[@class='address_address1 address_address2'])[3]");
    private final By STATE_ZIP_NAME_DELIVERY  = By.xpath("(//ul [@id='address_delivery']/li[@class='address_city address_state_name address_postcode'])");
    private final By COUNTRY_NAME_DELIVERY    = By.xpath("(//ul [@id='address_delivery']/li[@class='address_country_name'])");
    private final By ADDRESS_PHONE_DELIVERY    = By.xpath("(//ul [@id='address_delivery']/li[@class='address_phone'])");

    //billing address
    private final By NAME_BILLING             = By.xpath("//ul [@id='address_invoice']/li[@class='address_firstname address_lastname']");
    private final By COMPANY_BILLING          = By.xpath("(//ul [@id='address_invoice']/li[@class='address_address1 address_address2'])[1]");
    private final By ADDRESS_1_BILLING        = By.xpath("(//ul [@id='address_invoice']/li[@class='address_address1 address_address2'])[2]");
    private final By ADDRESS_2_BILLING        = By.xpath("(//ul [@id='address_invoice']/li[@class='address_address1 address_address2'])[3]");
    private final By STATE_ZIP_NAME_BILLING   = By.xpath("(//ul [@id='address_invoice']/li[@class='address_city address_state_name address_postcode'])");
    private final By COUNTRY_NAME_BILLING     = By.xpath("(//ul [@id='address_invoice']/li[@class='address_country_name'])");
    private final By ADDRESS_PHONE_BILLING     = By.xpath("(//ul [@id='address_invoice']/li[@class='address_phone'])");

    private final By PLACE_ORDER_BTN          = By.xpath("//div /a[@class='btn btn-default check_out']");



    // Actions
    public CheckoutPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseURL_Web")+checkoutEndpoint);
        return this;
    }

    public PaymentPage clickOnPlaceOrder(){
        driver.element().click(PLACE_ORDER_BTN);
        return new PaymentPage(driver);
    }


    // Validation

    public CheckoutPage verifyDeliveryAddress(String title ,String fName, String LName, String company,
                                              String address1, String address2,String city,String state,
                                              String zip, String country, String phone) {


        driver.validation().Equals(driver.element().getText(NAME_DELIVERY), (title + ". " + fName + " " + LName), " Delivery Name is not matched")
                .Equals(driver.element().getText(COMPANY_DELIVERY), company, " Delivery Company is not matched")
                .Equals(driver.element().getText(ADDRESS_1_DELIVERY), address1, " Delivery Address1 is not matched")
                .Equals(driver.element().getText(ADDRESS_2_DELIVERY), address2, " Delivery Address2 is not matched")
                .Equals(driver.element().getText(STATE_ZIP_NAME_DELIVERY), (zip + " " + city + " " + state), " Delivery CityStateZip is not matched")
                .Equals(driver.element().getText(COUNTRY_NAME_DELIVERY), country, " Delivery Country is not matched")
                .Equals(driver.element().getText(ADDRESS_PHONE_DELIVERY), phone, " Delivery Phone is not matched");

        return this;
    }


    public CheckoutPage verifyBillingAddress(String title ,String fName, String LName, String company,
                                              String address1, String address2,String city,String state,
                                              String zip, String country, String phone) {


        driver.validation().Equals(driver.element().getText(NAME_BILLING), (title + ". " + fName + " " + LName), " Billing Name is not matched")
                .Equals(driver.element().getText(COMPANY_BILLING), company, " Billing Company is not matched")
                .Equals(driver.element().getText(ADDRESS_1_BILLING), address1, " Billing Address1 is not matched")
                .Equals(driver.element().getText(ADDRESS_2_BILLING), address2, " Billing Address2 is not matched")
                .Equals(driver.element().getText(STATE_ZIP_NAME_BILLING), (zip + " " + city + " " + state), " Billing CityStateZip is not matched")
                .Equals(driver.element().getText(COUNTRY_NAME_BILLING), country, " Billing Country is not matched")
                .Equals(driver.element().getText(ADDRESS_PHONE_BILLING), phone, " Billing Phone is not matched");

        return this;
    }







}
