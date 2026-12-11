package com.example.selenium.lab7;

import com.example.selenium.common.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Chay: -Dbug=locator | wait | url. Khong truyen bug = ban dung. */
public class DebugLoginTest extends BaseTest {
    @Test
    public void login() throws InterruptedException {
        String bug = System.getProperty("bug", "");
        String url = bug.equals("url") ? "https://www.saucedemo.com/sai-trang"
                : "https://www.saucedemo.com/";
        driver().get(url);
        System.out.println("[DEBUG] URL=" + driver().getCurrentUrl() + " | title=" + driver().getTitle());

        By user = By.id(bug.equals("locator") ? "username" : "user-name"); // loi 1
        System.out.println("[DEBUG] so phan tu khop " + user + " = " + driver().findElements(user).size());
        driver().findElement(user).sendKeys("standard_user");
        driver().findElement(By.id("password")).sendKeys("secret_sauce");
        driver().findElement(By.id("login-button")).click();

        if (Boolean.getBoolean("observe")) Thread.sleep(3000); // chi de quan sat

        By menuLink = By.id("logout_sidebar_link");
        driver().findElement(By.id("react-burger-menu-btn")).click();
        if (bug.equals("wait")) {
            driver().findElement(menuLink).click(); // loi 2: menu chua truot ra
        } else {
            waitFor().until(ExpectedConditions.elementToBeClickable(menuLink)).click();
        }
        Assert.assertTrue(driver().findElement(By.id("login-button")).isDisplayed());
    }
}
