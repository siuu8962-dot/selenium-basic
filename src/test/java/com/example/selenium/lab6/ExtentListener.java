package com.example.selenium.lab6;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.*;
import java.util.Arrays;

public class ExtentListener implements ITestListener {
    private final ExtentReports extent = new ExtentReports();

    public ExtentListener() {
        extent.attachReporter(new ExtentSparkReporter("target/extent/index.html"));
    }

    private ExtentTest node(ITestResult r) {
        return extent.createTest(r.getTestClass().getRealClass().getSimpleName() + "."
                + r.getName() + " " + Arrays.toString(r.getParameters()));
    }

    @Override public synchronized void onTestSuccess(ITestResult r) { node(r).pass("PASS"); }
    @Override public synchronized void onTestFailure(ITestResult r) { node(r).fail(r.getThrowable()); }
    @Override public synchronized void onTestSkipped(ITestResult r) { node(r).skip("SKIP"); }
    @Override public synchronized void onFinish(ITestContext c) { extent.flush(); }
}
