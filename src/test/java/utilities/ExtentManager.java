package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports getReport() {

        ExtentSparkReporter reporter =
                new ExtentSparkReporter("report.html");

        reporter.config().setReportName("OrangeHRM Automation");

        reporter.config().setDocumentTitle("Test Results");

        ExtentReports extent = new ExtentReports();

        extent.attachReporter(reporter);

        extent.setSystemInfo("Tester", "Anant");

        return extent;
    }
}