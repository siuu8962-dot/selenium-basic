package com.example.selenium.lab6;

import com.example.selenium.common.BaseTest;
import org.testng.annotations.*;

public class LoginDataDrivenTest extends BaseTest {
    private static final String PASS = "secret_sauce";
    private static final String NO_MATCH = "do not match";

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"Thanh cong",        "standard_user",   PASS,         "SUCCESS"},
                {"Sai username",      "wrong_user",      PASS,         NO_MATCH},
                {"Sai password",      "standard_user",   "wrong_pass", NO_MATCH},
                {"Username rong",     "",                PASS,         "Username is required"},
                {"Password rong",     "standard_user",   "",           "Password is required"},
                {"Bi khoa",           "locked_out_user", PASS,         "locked out"},
                {"Thua khoang trang", " standard_user ", PASS,         NO_MATCH},
                {"Viet HOA",          "STANDARD_USER",   PASS,         NO_MATCH},
                {"SQL injection",     "' OR '1'='1",     PASS,         NO_MATCH},
        };
    }

    @Test(dataProvider = "loginData", groups = {"regression", "login"})
    public void login(String name, String user, String pass, String expected) {
        System.out.println("Bo du lieu: " + name + " | user='" + user + "'");
        SauceLogin.login(driver(), user, pass);
        SauceLogin.verify(driver(), expected);
    }
}
