package com.automation.exercise.ui;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.drivers.UITest;
import com.automation.exercise.pages.ProductsPage;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.BaseTest;
import com.automation.exercise.utils.dataReader.JsonReader;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


@Epic("Automation Exercise")
@Feature("UI User Management")
// @Stroy("Login Test")
@Owner("Kareem")
@UITest
public class ProductsTest extends BaseTest {


    @Test
    @Description("Search for product")
    public void searchForProduct() {

        new ProductsPage(driver)
                .navigate()
                .searchProduct(testData.getJsonReader("searchedProduct.name"))
                .validateProductAddedToCart(
                        testData.getJsonReader("searchedProduct.name"),
                        testData.getJsonReader("searchedProduct.price"));

    }


    @Test
    @Description("Add Product to the cart without logging in")
    public void addProductToCartWithoutLogin(){
        new ProductsPage(driver)
                .navigate()
                .clickOnAddToCart(testData.getJsonReader("searchedProduct.name"))
                .validateItemAddedLabel( testData.getJsonReader("messages.cartAdded"))
                .clickOnViewCart()
                .verifyProductDetailsOnCart(
                        testData.getJsonReader("product.name"),
                        testData.getJsonReader("product.price"),
                        testData.getJsonReader("product.quantity"),
                        testData.getJsonReader("product.total")
                );

    }







    // Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("products-data");
    }



    @BeforeMethod
    public void setUp(){
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
        driver.browser().closeExtensionTab("PordaAI");

    }

    @AfterMethod
    public void tearDown(){
        // driver.quitDriver();
    }
}
