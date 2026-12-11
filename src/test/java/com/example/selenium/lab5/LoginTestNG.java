package com.example.selenium.lab5;

import com.example.selenium.common.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTestNG extends BaseTest {
    private void login(String user, String pass) {
        driver().get("https://www.saucedemo.com/");
        driver().findElement(By.id("user-name")).sendKeys(user);
        driver().findElement(By.id("password")).sendKeys(pass);
        driver().findElement(By.id("login-button")).click();
    }

    private String error() {
        return driver().findElement(By.cssSelector("[data-test='error']")).getText();
    }

    @Test(priority = 1)
    public void loginWithValidAccount() {
        login("standard_user", "secret_sauce");
        Assert.assertTrue(driver().getCurrentUrl().contains("inventory.html"));
    }

    @Test(priority = 2)
    public void loginWithWrongUsername() {
        login("sai_user", "secret_sauce");
        Assert.assertTrue(error().contains("do not match"));
    }

    @Test(priority = 3)
    public void loginWithWrongPassword() {
        login("standard_user", "sai_mat_khau");
        Assert.assertEquals(error(),
                "Epic sadface: Username and password do not match any user in this service");
    }
}
