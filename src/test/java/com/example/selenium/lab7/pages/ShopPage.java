package com.example.selenium.lab7.pages;

import org.openqa.selenium.WebDriver;

/** Page Object so khai cho luong mua hang saucedemo. */
public class ShopPage extends BasePage {
    public ShopPage(WebDriver driver) { super(driver); }

    public ShopPage login(String user) {
        driver.get("https://www.saucedemo.com/");
        type(test("username"), user);
        type(test("password"), "secret_sauce");
        click(test("login-button"));
        return this;
    }

    public ShopPage add(String slug)    { click(test("add-to-cart-" + slug)); wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(test("remove-" + slug))); return this; }
    public ShopPage remove(String slug) { click(test("remove-" + slug)); wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(test("add-to-cart-" + slug))); return this; }
    public ShopPage openCart()          { click(test("shopping-cart-link")); wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("cart.html")); return this; }

    public ShopPage checkout(String first, String last, String zip) {
        click(test("checkout"));
        type(test("firstName"), first);
        type(test("lastName"), last);
        type(test("postalCode"), zip);
        click(test("continue"));
        return this;
    }

    public String finish() {
        click(test("finish"));
        return text(test("complete-header"));
    }
}
