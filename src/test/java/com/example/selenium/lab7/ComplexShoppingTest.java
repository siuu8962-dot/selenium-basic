package com.example.selenium.lab7;

import com.example.selenium.common.BaseTest;
import com.example.selenium.lab7.pages.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;

public class ComplexShoppingTest extends BaseTest {
    @DataProvider
    public Object[][] customers() {
        return new Object[][]{
                {"Bao", "Le", "550000"},
                {"An", "Nguyen", "700000"},
                {"Binh", "Tran", "100000"}
        };
    }

    private void log(int step, String message) {
        System.out.println("[Thread " + Thread.currentThread().getId() + "] B" + step + ": " + message);
    }

    @Test(dataProvider = "customers", groups = "regression")
    public void shopping(String first, String last, String zip) {
        ShopPage page = new ShopPage(driver());
        log(1, "Dang nhap"); page.login("standard_user");
        log(2, "Sap xep gia tang dan");
        new Select(driver().findElement(BasePage.test("product-sort-container"))).selectByValue("lohi");
        log(3, "Them Backpack"); page.add("sauce-labs-backpack");
        log(4, "Them Bike Light"); page.add("sauce-labs-bike-light");
        log(5, "Xoa Bike Light"); page.remove("sauce-labs-bike-light");

        log(6, "Kiem tra popup khuyen mai (khong bat buoc)");
        try {
            driver().findElement(By.id("promo-popup-close")).click();
        } catch (NoSuchElementException e) {
            log(6, "Khong co popup, tiep tuc"); // loi duoc phep bo qua
        }

        log(7, "Mo gio hang"); page.openCart();
        Assert.assertEquals(driver().findElements(By.className("cart_item")).size(), 1);
        log(8, "Dien thong tin " + first); page.checkout(first, last, zip);
        log(9, "Hoan tat don hang");
        try {
            Assert.assertEquals(page.finish(), "Thank you for your order!");
        } catch (TimeoutException e) {
            System.out.println("Timeout tai URL: " + driver().getCurrentUrl());
            throw e; // log them roi van FAIL
        }
        log(10, "Quay ve trang san pham"); page.click(BasePage.test("back-to-products"));
        Assert.assertTrue(driver().getCurrentUrl().contains("inventory"));
    }
}
