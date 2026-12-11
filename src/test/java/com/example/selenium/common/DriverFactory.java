package com.example.selenium.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.edge.*;
import org.openqa.selenium.firefox.*;
import java.util.Map;

/** Factory don gian. Selenium Manager (co san) tu tai driver phu hop. */
public class DriverFactory {
    public static WebDriver create(String browser) {
        boolean headless = Boolean.getBoolean("headless"); // -Dheadless=true khi chay CI
        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "firefox" -> {
                FirefoxOptions o = new FirefoxOptions();
                if (headless) o.addArguments("-headless");
                driver = new FirefoxDriver(o);
            }
            case "edge" -> {
                EdgeOptions o = new EdgeOptions();
                if (headless) o.addArguments("--headless=new");
                driver = new EdgeDriver(o);
            }
            case "chrome" -> {
                ChromeOptions o = new ChromeOptions();
                // Tat popup canh bao mat khau cua Chrome tren saucedemo
                o.setExperimentalOption("prefs", Map.of(
                        "credentials_enable_service", false,
                        "profile.password_manager_leak_detection", false));
                if (headless) o.addArguments("--headless=new", "--no-sandbox");
                driver = new ChromeDriver(o);
            }
            default -> throw new IllegalArgumentException("Trinh duyet khong ho tro: " + browser);
        }
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1366, 900));
        return driver;
    }
}
