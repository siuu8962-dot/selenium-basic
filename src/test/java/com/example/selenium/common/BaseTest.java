package com.example.selenium.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import java.time.Duration;

public abstract class BaseTest {
    // ThreadLocal: moi luong mot driver, bat buoc khi chay parallel
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    @Parameters("browser")
    @BeforeMethod(alwaysRun = true) // alwaysRun de van chay khi loc theo group
    public void setUp(@Optional("") String browser) {
        String name = browser.isEmpty() ? System.getProperty("browser", "chrome") : browser;
        DRIVER.set(DriverFactory.create(name));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (DRIVER.get() != null) DRIVER.get().quit();
        DRIVER.remove();
    }

    protected WebDriver driver() { return DRIVER.get(); }

    protected WebDriverWait waitFor() {
        return new WebDriverWait(driver(), Duration.ofSeconds(10));
    }
}
