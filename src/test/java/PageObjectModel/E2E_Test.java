package PageObjectModel;

import java.util.*;
import TestComponent.BaseTest;
import data.dataReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import pageObject.CheckOutPage;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.ProductPage;

import java.util.HashMap;

public class E2E_Test extends BaseTest {

    @Test(dataProvider = "getUserData", dataProviderClass = dataReader.class)
    public void everShopE2ETest(HashMap<String, Object> input) throws InterruptedException {
        LoginPage login = new LoginPage(BaseTest.getDriver());
        login.openLoginPage(input.get("url").toString());
        login.login(input.get("email").toString(),input.get("password").toString() );

        HomePage home = new HomePage(BaseTest.getDriver());
        home.navigateToCategory(input.get("category").toString());
        home.actionFilter(new Actions(BaseTest.getDriver()),
                input.get("minSliderOffset").toString(),
                input.get("size").toString(),
                input.get("color").toString(),
                input.get("brand").toString());

        ProductPage productPage = new ProductPage(BaseTest.getDriver());
        productPage.selectProduct(input.get("productName").toString(),
                input.get("variantColor").toString(),
                input.get("variantSize").toString());
        productPage.proceedToCheckout();

        CheckOutPage checkOut = new CheckOutPage(BaseTest.getDriver());
        checkOut.fillshippingdetails(input.get("fullName").toString(),
                input.get("phNumber").toString(),
                input.get("address").toString(),
                input.get("city").toString(),
                Integer.parseInt(input.get("countryIndex").toString()),
                Integer.parseInt(input.get("provinceIndex").toString()),
                input.get("postCode").toString());

        checkOut.captureAlertMessage();





    }


}
