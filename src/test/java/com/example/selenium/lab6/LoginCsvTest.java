package com.example.selenium.lab6;

import com.example.selenium.common.BaseTest;
import org.testng.annotations.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class LoginCsvTest extends BaseTest {
    @DataProvider(name = "csv")
    public Object[][] readCsv() throws IOException {
        InputStream in = getClass().getResourceAsStream("/login_data.csv");
        if (in == null) throw new FileNotFoundException("Thieu login_data.csv");
        try (BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            return r.lines().skip(1) // bo dong tieu de
                    .filter(line -> !line.isBlank())
                    .map(line -> (Object[]) line.split(",", -1)) // -1: giu cot rong
                    .toArray(Object[][]::new);
        }
    }

    @Test(dataProvider = "csv", groups = {"regression", "login"})
    public void loginFromCsv(String name, String user, String pass, String expected) {
        System.out.println("CSV -> " + name + " | user='" + user + "' | mong doi: " + expected);
        SauceLogin.login(driver(), user, pass);
        SauceLogin.verify(driver(), expected);
    }
}
