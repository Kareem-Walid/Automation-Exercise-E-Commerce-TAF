package com.automation.exercise.listeners;

import com.automation.exercise.FileUtils;
import com.automation.exercise.drivers.UITest;
import com.automation.exercise.drivers.WebDriverProvider;
import com.automation.exercise.media.ScreenRecordManager;
import com.automation.exercise.media.ScreenShotManager;
import com.automation.exercise.utils.dataReader.PropertyReader;
import com.automation.exercise.utils.logs.LogsManager;
import com.automation.exercise.utils.report.AllureAttachmentManager;
import com.automation.exercise.utils.report.AllureConstants;
import com.automation.exercise.utils.report.AllureEnvironmentManager;
import com.automation.exercise.utils.report.AllureReportGenerator;
import com.automation.exercise.validation.Validation;
import org.openqa.selenium.WebDriver;

import org.testng.*;

import java.io.File;

public class TestNGListeners implements ISuiteListener, IExecutionListener, IInvokedMethodListener, ITestListener{

    public void onStart(ISuite suite) {

        suite.getXmlSuite().setName("Automaton Exercise");
    }

    public void onExecutionStart() {
        LogsManager.info("Test Execution started");
        cleanTestOutputDirectories();
        LogsManager.info("Directories cleaned");
        createTestOutputDirectories();
        LogsManager.info("Directories created");
        PropertyReader.loadProperties();
        LogsManager.info("Properties loaded");
        AllureEnvironmentManager.setEnvironmentVariables();
        LogsManager.info("Allure environment set");
    }

    public void onExecutionFinish() {
        try {
            AllureReportGenerator.copyHistory();
            AllureReportGenerator.generateReports(false);
            AllureReportGenerator.generateReports(true);
            AllureReportGenerator.openReport(AllureReportGenerator.renameReport());

        } catch (Throwable t) {
            t.printStackTrace();
        }
    }



    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {

        if(method.isTestMethod())
        {
            if (isUITest(testResult)){
                ScreenRecordManager.startRecording();
            }
            LogsManager.info("Test Case: "+testResult.getName()+" started");
        }
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        WebDriver driver = null;
        if (method.isTestMethod()) {

            if (isUITest(testResult)){
                ScreenRecordManager.stopRecording(testResult.getName());
                if (testResult.getInstance() instanceof WebDriverProvider provider)
                    driver = provider.getWebDriver();

                // TODO: Delete it
                LogsManager.info("Status = " + testResult.getStatus() + " | driver = " + driver);
                switch (testResult.getStatus()) {
                    case ITestResult.SUCCESS ->
                            ScreenShotManager.takeFullPageScreenshot(driver, "passed-" + testResult.getName());
                    case ITestResult.FAILURE ->
                            ScreenShotManager.takeFullPageScreenshot(driver, "failed-" + testResult.getName());
                    case ITestResult.SKIP ->
                            ScreenShotManager.takeFullPageScreenshot(driver, "skipped-" + testResult.getName());
                }
                AllureAttachmentManager.attachRecords(testResult.getName());

            }

            Validation.assertAll(testResult);
            AllureAttachmentManager.attachLogs();
        }

    }

    public void onTestSuccess(ITestResult result) {
             LogsManager.info("Test Case " + result.getName() + " passed");
    }

    public void onTestFailure(ITestResult result) {
            LogsManager.info("Test Case " + result.getName() + " failed");
    }

    public void onTestSkipped(ITestResult result) {
            LogsManager.info("Test Case " + result.getName() + " skipped");
    }


    private void cleanTestOutputDirectories() {
        FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        FileUtils.cleanDirectory(new File(ScreenShotManager.SCREENSHOTS_PATH));
        FileUtils.cleanDirectory(new File(ScreenRecordManager.RECORDINGS_PATH));
        FileUtils.cleanDirectory(new File("src/test/resources/downloads"));
        // FileUtils.forceDelete(new File(LogsManager.LOGS_PATH + File.separator + "test.log"));
    }


    private void createTestOutputDirectories() {
            FileUtils.createDirectory(ScreenShotManager.SCREENSHOTS_PATH);
            FileUtils.createDirectory(ScreenRecordManager.RECORDINGS_PATH);
            FileUtils.createDirectory("src/test/resources/downloads");
    }


    private boolean isUITest(ITestResult result) {
        return result.getTestClass().getRealClass().isAnnotationPresent(UITest.class)
                || result.getMethod().getConstructorOrMethod().getMethod().isAnnotationPresent(UITest.class);
    }


}
