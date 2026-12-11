package com.example.selenium.lab6;

import org.openqa.selenium.*;
import org.testng.Assert;

class SauceLogin {
    static void login(WebDriver d, String user, String pass) {
        d.get("https://www.saucedemo.com/");
        d.findElement(By.id("user-name")).sendKeys(user);
        d.findElement(By.id("password")).sendKeys(pass);
        d.findElement(By.id("login-button")).click();
    }

    /** expected = "SUCCESS" hoac mot phan thong bao loi. */
    static void verify(WebDriver d, String expected) {
        if (expected.equals("SUCCESS")) {
            Assert.assertTrue(d.getCurrentUrl().contains("inventory.html"), "Phai vao trang san pham");
        } else {
            String actual = d.findElement(By.cssSelector("[data-test='error']")).getText();
            Assert.assertTrue(actual.contains(expected), "Loi thuc te: " + actual);
        }
    }
}
