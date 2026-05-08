package com.autoqa.listeners;

import com.autoqa.utils.ExtentReportManager;
import com.autoqa.utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.lang.reflect.Field;

public class TestListener implements ITestListener {
    private ExtentReports extent = ExtentReportManager.getInstance();

    private WebDriver getDriver(ITestResult result) {
        try {
            Object instance = result.getInstance();
            Field field = instance.getClass().getSuperclass().getDeclaredField("driver");
            field.setAccessible(true);
            return (WebDriver) field.get(instance);
        } catch (Exception e) { return null; }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = getDriver(result);
        if (driver != null) {
            String path = ScreenshotUtil.capture(driver, result.getName());
            System.out.println("Screenshot saved: " + path);
        }
    }

    @Override public void onTestStart(ITestResult result) {}
    @Override public void onTestSuccess(ITestResult result) {}
    @Override public void onTestSkipped(ITestResult result) {}
    @Override public void onFinish(ITestContext context) { extent.flush(); }
}