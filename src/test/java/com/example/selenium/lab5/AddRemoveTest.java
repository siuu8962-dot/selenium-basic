package com.example.selenium.lab5;

import com.example.selenium.common.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddRemoveTest extends BaseTest {
    private static final By ADD = By.xpath("//button[normalize-space()='Add Element']");
    private static final By DELETES = By.cssSelector("#elements > button.added-manually");

    @Test
    public void addThenDelete() {
        driver().get("https://the-internet.herokuapp.com/add_remove_elements/");
        for (int i = 0; i < 3; i++) driver().findElement(ADD).click();
        Assert.assertEquals(driver().findElements(DELETES).size(), 3);

        // Theo vi tri: nut Delete thu 2
        driver().findElement(By.xpath("(//button[text()='Delete'])[2]")).click();
        Assert.assertEquals(driver().findElements(DELETES).size(), 2);

        // Theo text chua noi dung + quan he cha-con
        System.out.println(driver().findElement(
                By.xpath("//h3[contains(text(),'Add/Remove')]")).getText());
        System.out.println("Nut con cua #elements: " + driver().findElements(
                By.xpath("//div[@id='elements']/child::button")).size());
    }
}
