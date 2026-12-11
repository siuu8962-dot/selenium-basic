package com.example.selenium.lab6;

import com.example.selenium.common.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.*;

public class ProductTest extends BaseTest {
    @BeforeMethod(alwaysRun = true) // chay sau setUp cua lop cha
    public void loginFirst() {
        SauceLogin.login(driver(), "standard_user", "secret_sauce");
    }

    @Test(groups = {"smoke", "regression", "product"})
    public void showsSixProducts() {
        Assert.assertEquals(driver().findElements(By.className("inventory_item")).size(), 6);
    }

    @Test(groups = {"regression", "product"})
    public void addToCart() {
        driver().findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Assert.assertEquals(driver().findElement(By.className("shopping_cart_badge")).getText(), "1");
    }
}
