package com.automation.exercise.pages;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.utils.dataReader.PropertyReader;
import com.automation.exercise.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.List;

public class ProductsPage {


    private final GUIDriver driver;
    public NavigationBarComponent navigationBar;


    public ProductsPage(GUIDriver driver) {
        this.driver = driver;
        this.navigationBar = new NavigationBarComponent(driver);
    }

    // Variable
    private final String PRODUCT_PAGE = PropertyReader.getProperty("baseURL_Web") + "/products";


    // Locator
    private final By SEARCH_INPUT = By.cssSelector("[id='search_product']");
    private final By SEARCH_BTN = By.cssSelector("[id='submit_search']");
    private final By ITEM_ADDED_LABEL = By.cssSelector(".modal-body > p");
    private final By CART_BTN = By.cssSelector("p > [href=\"/view_cart\"]");
    private final By CONTINUE_SHOPPING_BTN = By.cssSelector(".modal-footer >button");
    private final By ALL_PRODUCTS_NAME = By.xpath("//div[@class='features_items']//div[@class='productinfo text-center']/p");


    // Dynamic Locator
    private By productCard(String productName) {
        return By.xpath("//div[@class='single-products'][.//p[normalize-space()='" + productName + "']]");
    }

    @Step("Get product name")
    private By productName(String productName) {
        return By.xpath("//div[@class='overlay-content'] /p[ .='" + productName + "']");
    }

    @Step("Get product price")
    private By productPrice(String productName) {
        return By.xpath("//div[@class='features_item'] //div[@class='overlay-content' ] /p[ .='" + productName + "'] //preceding-sibling :: h2");
    }

    @Step("Hover on product")
    private By hoverOnProduct(String productName) {
        return By.xpath("//div[@class='features_item'] //div[@class='productinfo text-center' ] /p[ .='" + productName + "'] ");
    }

    @Step("Click on add to cart")
    private By addToCartButton(String productName) {
        return By.xpath("//div[@class='features_items'] //div[@class='overlay-content' ] /p[ .= '" + productName + "' ] //following-sibling: :a");
    }

    @Step("Click on view product")
    private By viewProduct(String productName) {
        return By.xpath("//p[ .= '"+ productName + "'] //following :: div[@class='choose'][1]");
    }


    // ===========================================================
    // Actions
    @Step("Navigate to products page")
    public ProductsPage navigate(){
        driver.browser().navigateTo(PRODUCT_PAGE);
        return this;
    }

    @Step("Search product")
    public ProductsPage searchProduct(String productName) {
        driver.element()
                .type(SEARCH_INPUT, productName)
                .click(SEARCH_BTN);
        return this;
    }

    @Step("Click on add to cart")
    public ProductsPage clickOnAddToCart(String productName){
        driver.element().hover(hoverOnProduct(productName))
                .click(addToCartButton(productName));
        return this;
    }

    @Step("Click on view product")
    public ProductDetailsPage clickOnViewProduct(String productName){
        driver.element().click(viewProduct(productName)) ;
        return new ProductDetailsPage(driver);
    }

    @Step("Click on continue shopping")
    public ProductsPage clickOnContinueShopping(){
        driver.element().click(CONTINUE_SHOPPING_BTN);
        return this;
    }

    @Step("Click on view cart")
    public CartPage clickOnViewCart(){
        driver.element().click(CART_BTN);
        return new CartPage(driver);
    }

    // ==========================================================================================
    // Validations
    @Step("Validate product added to cart")
    public ProductsPage validateSearchedProductDetails(String productName, String productPrice){
        driver.element().hover(productCard(productName));

        String actualProductName = driver.element().getText(productName(productName));
        String actualProductPrice = driver.element().getText(this.productPrice(productName));
        driver.validation().Equals(actualProductName, productName, "Product name does not match");
        driver.validation().Equals(actualProductPrice, productPrice, "Product price does not match");
        return this;
    }


    @Step("Validate item added label")
    public ProductsPage validateItemAddedLabel(String expectedText) {
        String actualTxt = driver.element().getText(ITEM_ADDED_LABEL);
        LogsManager.info("Validating item added label: " + actualTxt);
        driver.verification().Equals(actualTxt, expectedText, "Item added label does not match expected text");
        return this;
    }

    @Step("Validate all search results contain keyword: {keyword}")
    public ProductsPage validateAllSearchResultsContainKeyword(String keyword) {
        List<String> names = driver.element().getTextOfAll(ALL_PRODUCTS_NAME);
        LogsManager.info("Products found: " + names);

        for (String name : names) {
            boolean contains = name.toLowerCase().contains(keyword.toLowerCase());
            driver.validation().Equals(String.valueOf(contains), "true",
                    "Product '" + name + "' does not contain keyword '" + keyword + "'");
        }

        return this;
    }


}
