package com.example.selenium.lab7;

import com.example.selenium.common.BaseTest;
import com.example.selenium.lab7.pages.ShopPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutFlowTest extends BaseTest {
    @Test(groups = {"smoke", "regression"})
    public void loginAddToCartCheckout() {
        String result = new ShopPage(driver())
                .login("standard_user")
                .add("sauce-labs-backpack")
                .openCart()
                .checkout("Bao", "Le", "550000")
                .finish();
        Assert.assertEquals(result, "Thank you for your order!");
    }
}
