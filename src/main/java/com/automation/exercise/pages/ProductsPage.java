package com.automation.exercise.pages;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.utils.dataReader.PropertyReader;
import com.automation.exercise.utils.logs.LogsManager;
import org.openqa.selenium.By;

public class ProductsPage {


    private final GUIDriver driver;
    public NavigationBarComponent navigationBar;


    public ProductsPage(GUIDriver driver) {
        this.driver = driver;
        this.navigationBar = new NavigationBarComponent(driver);
    }

    // Variable
    private String PRODUCT_PAGE = "/products";

    // Locator
    private final By SEARCH_INPUT = By.cssSelector("[id='search_product']");
    private final By SEARCH_BTN = By.cssSelector("[id='submit_search']");
    private final By ITEM_ADDED_LABEL = By.cssSelector(".modal-body > p");
    private final By CART_BTN = By.cssSelector("p > [href=\"/view_cart\"]");
    private final By CONTINUE_SHOPPING_BTN = By.cssSelector(".modal-footer >button");



    // Dynamic Locator
    private By productName(String productName) {
        return By.xpath("//div[@class='overlay-content'] /p[ .='" + productName + "']");
    }

    private By productPrice(String productName) {
        return By.xpath("//div[@class='overlay-content' ] /p[ .='" + productName + "'] //preceding-sibling :: h2");
    }

    private By hoverOnProduct(String productName) {
        return By.xpath("//div[@class='productinfo text-center' ] /p[ .='" + productName + "'] ");
    }

    private By addToCartButton(String productName) {
        return By.xpath("//div[@class='productinfo text-center' ] /p[ .='" + productName + "'] //following-sibling :: a");
    }

    private By viewProduct(String productName) {
        return By.xpath("//p[ .= '"+ productName + "'] //following :: div[@class='choose'][1]");
    }


    // Actions

    public ProductsPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseURL_Web")+PRODUCT_PAGE);
        return this;
    }

    public ProductsPage searchProduct(String productName) {
        driver.element()
                .type(SEARCH_INPUT, productName)
                .click(SEARCH_BTN);
        return this;
    }

    public ProductsPage clickOnAddToCart(String productName){
        driver.element().hover(hoverOnProduct(productName))
                .click(addToCartButton(productName));
        return this;
    }

    public ProductDetailsPage clickOnViewProduct(String productName){
        driver.element().hover(viewProduct(productName)) ;
        return new ProductDetailsPage(driver);
    }

    public ProductsPage clickOnContinueShopping(){
        driver.element().click(CONTINUE_SHOPPING_BTN);
        return this;
    }

    public CartPage clickOnViewCart(){
        driver.element().click(CART_BTN);
        return new CartPage(driver);
    }


    // Validations
    public ProductsPage validateProductAddedToCart(String productName, String productPrice){
        String actualProductName = driver.element().hover(productName(productName)).getText(productPrice(productName));
        String actualProductPrice = driver.element().hover(productName(productName)).getText(this.productPrice(productName));
        LogsManager.info("Validating product added to cart: " + actualProductName + " with price: " + actualProductPrice);
        driver.validation().Equals(actualProductName, productName, "Product name does not match");
        driver.validation().Equals(actualProductPrice, productPrice, "Product price does not match");
        return this;
    }

    public ProductsPage validateItemAddedLabel(String expectedText) {
        String actualTxt = driver.element().getText(ITEM_ADDED_LABEL);
        LogsManager.info("Validating item added label: " + actualTxt);
        driver.verification().Equals(actualTxt, expectedText, "Item added label does not match expected text");
        return this;
    }

}
