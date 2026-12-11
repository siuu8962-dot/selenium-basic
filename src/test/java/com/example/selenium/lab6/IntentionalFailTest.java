package com.example.selenium.lab6;

import com.example.selenium.common.BaseTest;
import org.testng.annotations.Test;

/** FAIL co chu dich de xem report. Chi nam trong testng-report.xml. */
public class IntentionalFailTest extends BaseTest {
    @Test
    public void expectSuccessWithWrongPassword() {
        SauceLogin.login(driver(), "standard_user", "wrong_pass");
        SauceLogin.verify(driver(), "SUCCESS");
    }

    @Test(dependsOnMethods = "expectSuccessWithWrongPassword")
    public void skippedBecauseLoginFailed() { }
}
