package com.automation.exercise.ui;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.drivers.UITest;
import com.automation.exercise.pages.ProductsPage;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.BaseTest;
import com.automation.exercise.utils.dataReader.JsonReader;
import com.automation.exercise.utils.report.TestType;
import io.qameta.allure.*;
import jdk.jfr.Description;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


@Epic("Automation Exercise")
@Feature("UI User Management")
@Story("Cart Test")
@Owner("Kareem")
@UITest
public class CartTest extends BaseTest {




    @Test(description = "Add Product to the cart", groups = {"regression"})
    @Description("Verify product details on cart")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("CT-TC-01")
    @TestType("Positive")
    public void verifyProductDetailsOnCart()
    {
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













    // ==================================================================================
    // Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("Cart-data");
    }



    @BeforeMethod
    public void setUp(){
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
        //driver.browser().closeExtensionTab();

    }

    @AfterMethod
    public void tearDown(){
        // driver.quitDriver();
    }


}
