package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    private static ExtentTest test;

    String repName;

    public static ExtentTest currentTest() {
        return test;
    }

    @Override
    public void onStart(ITestContext testContext) {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";
        sparkReporter = new ExtentSparkReporter(new File(projectPaths.REPORTS_PATH, repName));

        sparkReporter.config().setDocumentTitle("Blazedemo Automation Report");
        sparkReporter.config().setReportName("Flight Booking Test Report");
        sparkReporter.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "Blazedemo");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "Demo");
        extent.setSystemInfo("Operating System", testContext.getCurrentXmlTest().getParameter("os"));
        extent.setSystemInfo("Browser", testContext.getCurrentXmlTest().getParameter("browser"));

        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Groups", includedGroups.toString());
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        //test.assignCategory(result.getMethod().getGroups());
        result.setAttribute("extentTest", test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, result.getName() + " got successfully executed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.log(Status.FAIL, result.getName() + " got failed");
        test.log(Status.INFO, result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // a test skipped by a dependency may not have been started
        if (result.getAttribute("extentTest") == null) {
            onTestStart(result);
        }
        test.log(Status.SKIP, result.getName() + " got skipped");
        if (result.getThrowable() != null) {
            test.log(Status.INFO, result.getThrowable());
        }
    }

    @Override
    public void onFinish(ITestContext testContext) {
        extent.flush();

        try {
            Desktop.getDesktop().browse(new File(projectPaths.REPORTS_PATH, repName).toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}