package Listeners;


import Utilites.ScreenShotManager;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.TestBase;

import java.io.FileInputStream;

public class TestNGListeners implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("START: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("TestCase Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("TestCase Failed: " + result.getName());
        try {
            String path = ScreenShotManager.takeScreenShot(TestBase.getWebdriver(), result.getName());
            attachScreenShotToAllureReport(path);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Suite Finished: " + context.getName());
    }

    private void attachScreenShotToAllureReport(String path) {
        try {
            FileInputStream fileInputStream = new FileInputStream(path);
            Allure.attachment("Failure ScreenShot", "image/png", fileInputStream,
                    AttachmentOptions.withFileExtension(".png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}