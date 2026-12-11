package com.example.selenium.lab5;

import com.example.selenium.common.BaseTest;
import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class LocatorPracticeTest extends BaseTest {
    @DataProvider
    public Object[][] locators() {
        return new Object[][]{
                {By.id("user-name")},
                {By.name("user-name")},
                {By.className("form_input")},
                {By.tagName("input")},
                {By.cssSelector("input[data-test='username']")},
                {By.xpath("//input[@placeholder='Username']")}
        };
    }

    @Test(dataProvider = "locators")
    public void findUsername(By locator) {
        driver().get("https://www.saucedemo.com/");
        WebElement e = driver().findElement(locator);
        System.out.println(locator + " -> tag=" + e.getTagName()
                + ", id=" + e.getDomAttribute("id")
                + ", placeholder=" + e.getDomAttribute("placeholder"));
        Assert.assertEquals(e.getDomAttribute("id"), "user-name");
    }

    @Test
    public void elementNotFound() {
        driver().get("https://www.saucedemo.com/");
        NoSuchElementException ex = Assert.expectThrows(NoSuchElementException.class,
                () -> driver().findElement(By.id("khong-ton-tai")));
        System.out.println("Bat duoc: " + ex.getClass().getSimpleName());
    }
}
