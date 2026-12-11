package com.example.selenium.lab7;

import com.example.selenium.common.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class ExceptionHandlingTest extends BaseTest {
    private static final String SITE = "https://the-internet.herokuapp.com";

    /** Tien ich chung: chay action, neu dung loai loi mong doi thi log va phuc hoi. */
    private void handle(Class<? extends WebDriverException> type, String message,
                        Runnable action, Runnable recovery) {
        try {
            action.run();
            Assert.fail("Khong phat sinh " + type.getSimpleName());
        } catch (WebDriverException e) {
            if (!type.isInstance(e)) throw e; // loi khac: de test FAIL
            System.out.println("[" + e.getClass().getSimpleName() + "] " + message);
            System.out.println("   Chi tiet: " + e.getMessage().split("\n")[0]);
            recovery.run();
            System.out.println("   -> Da phuc hoi");
        }
    }

    @Test
    public void noSuchElement() {
        driver().get(SITE + "/login");
        handle(NoSuchElementException.class, "Khong tim thay o tai khoan, thu locator du phong",
                () -> driver().findElement(By.id("user")),
                () -> driver().findElement(By.name("username")).sendKeys("tomsmith"));
    }

    @Test
    public void timeout() {
        driver().get(SITE + "/dynamic_loading/1");
        driver().findElement(By.cssSelector("#start button")).click();
        By done = By.id("finish");
        handle(TimeoutException.class, "Trang tai cham hon 2 giay, cho them toi da 10 giay",
                () -> new WebDriverWait(driver(), Duration.ofSeconds(2))
                        .until(ExpectedConditions.visibilityOfElementLocated(done)),
                () -> waitFor().until(ExpectedConditions.visibilityOfElementLocated(done)));
    }

    @Test
    public void notInteractable() {
        driver().get(SITE + "/dynamic_loading/1");
        handle(ElementNotInteractableException.class, "Phan tu dang an, bam Start de hien thi",
                () -> driver().findElement(By.cssSelector("#finish h4")).click(),
                () -> {
                    driver().findElement(By.cssSelector("#start button")).click();
                    waitFor().until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
                });
    }

    @Test
    public void staleElement() {
        driver().get(SITE + "/login");
        WebElement old = driver().findElement(By.id("username"));
        driver().navigate().refresh(); // DOM duoc dung lai
        handle(StaleElementReferenceException.class, "Phan tu cu, tim lai theo locator",
                () -> old.sendKeys("tomsmith"),
                () -> driver().findElement(By.id("username")).sendKeys("tomsmith"));
    }

    @Test
    public void unhandledAlert() {
        driver().get(SITE + "/javascript_alerts");
        driver().findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        handle(UnhandledAlertException.class, "Co alert chan thao tac, dong alert roi tiep tuc",
                () -> driver().findElement(By.id("result")).getText(),
                () -> {
                    try {
                        driver().switchTo().alert().accept();
                    } catch (NoAlertPresentException ignored) {
                        // Trinh duyet co the da tu dong alert khi bao loi
                    }
                    driver().findElement(By.id("result"));
                });
    }

    @Test
    public void failFastExample() {
        driver().get(SITE + "/login");
        Assert.assertThrows(NoSuchElementException.class,
                () -> driver().findElement(By.id("khong-co")));
    }
}
