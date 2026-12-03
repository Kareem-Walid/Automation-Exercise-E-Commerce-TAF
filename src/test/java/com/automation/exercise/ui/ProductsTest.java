package com.automation.exercise.ui;

import com.automation.exercise.drivers.GUIDriver;
import com.automation.exercise.drivers.UITest;
import com.automation.exercise.pages.ProductsPage;
import com.automation.exercise.pages.components.NavigationBarComponent;
import com.automation.exercise.BaseTest;
import com.automation.exercise.utils.dataReader.JsonReader;
import com.automation.exercise.utils.report.TestType;
import io.qameta.allure.*;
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


    // =========================================================================================
    @Test(description = "Search for product")
    @Description("Search for Product")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("PT-TC-01")
    @TestType("Positive")
    public void searchForProduct() {

        new ProductsPage(driver)
                .navigate()
                .searchProduct(testData.getJsonReader("searchedProduct.name"))
                .validateSearchedProductDetails(
                        testData.getJsonReader("searchedProduct.name"),
                        testData.getJsonReader("searchedProduct.price")
                );

    }


    // =========================================================================================
    @Test(description = "Search with keyword return all products containing keyword")
    @Description("Search with keyword return all products containing keyword")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("PT-TC-02")
    @TestType("Positive")
    public void validateAllSearchResultsContainKeyword() {
        new ProductsPage(driver)
                .navigate()
                .searchProduct(testData.getJsonReader("searchKeyword"))
                .validateAllSearchResultsContainKeyword(testData.getJsonReader("searchKeyword"));

    }



    // =========================================================================================

//    @Test(description = "verify View Product Redirect Correctly to the product page details")
//    @Description("verify View Product Redirect Correctly to the product page details")
//    @Severity(SeverityLevel.CRITICAL)
//    @TmsLink("PT-TC-03")
//    @TestType("Positive")
//    public void verifyViewProductRedirectCorrectly(){
//        new ProductsPage(driver)
//                .navigate()
//                .clickOnViewProduct(testData.getJsonReader("searchedProduct.name"))
//                .verifyProductDetailsPage(testData.getJsonReader("product.name"));
//    }





// =========================================================================================
//    @Test(description = "Add Product to the cart without logging in")
//    @Description("Add Product to the cart without logging in")
//    @Severity(SeverityLevel.CRITICAL)
//    @TmsLink("PT-TC-03")
//    @TestType("Positive")
//    public void addProductToCartWithoutLogin(){
//
//        new ProductsPage(driver)
//                .navigate()
//                .clickOnAddToCart(testData.getJsonReader("searchedProduct.name"))
//                .validateItemAddedLabel( testData.getJsonReader("messages.cartAdded"))
//                .clickOnViewCart()
//                .verifyProductDetailsOnCart(
//                        testData.getJsonReader("product.name"),
//                        testData.getJsonReader("product.price"),
//                        testData.getJsonReader("product.quantity"),
//                        testData.getJsonReader("product.total")
//                );
//
//    }






    // ======================================================================================
    // Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("products-data");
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
