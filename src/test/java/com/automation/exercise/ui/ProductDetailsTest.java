package com.automation.exercise.ui;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.drivers.UITest;
import com.automation.exercise.pages.ProductsPage;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.BaseTest;
import com.automation.exercise.utils.dataReader.JsonReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



@UITest
public class ProductDetailsTest extends BaseTest {



    @Test
    public void verifyProductDetailsTC()
    {
        new ProductsPage(driver)
                .navigate()
                .clickOnViewProduct(testData.getJsonReader("product.name"))
                .verifyProductDetails(
                        testData.getJsonReader("product.name"),
                        testData.getJsonReader("product.price"));
    }



    @Test
    public void verifyReviewMSGTC()
    {
        new ProductsPage(driver)
                .navigate()
                .clickOnViewProduct(testData.getJsonReader("product.name"))
                .addReview(testData.getJsonReader("product.name"),
                        testData.getJsonReader("product.email"),
                        testData.getJsonReader("product.review"))
                .verifyReviewMSG( testData.getJsonReader("product.review"));
    }




    // Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("product-details-data");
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
