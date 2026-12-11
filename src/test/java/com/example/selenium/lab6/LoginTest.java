package com.example.selenium.lab6;

import com.example.selenium.common.BaseTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test(groups = {"smoke", "regression", "login"})
    public void validLogin() {
        SauceLogin.login(driver(), "standard_user", "secret_sauce");
        SauceLogin.verify(driver(), "SUCCESS");
    }

    @Test(groups = {"regression", "login"})
    public void lockedUser() {
        SauceLogin.login(driver(), "locked_out_user", "secret_sauce");
        SauceLogin.verify(driver(), "locked out");
    }
}
