package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    static ExtentReports extentReports;

    public static ExtentReports getReportObject() {

        String path = "reports/index.html";

        ExtentSparkReporter reporter = new ExtentSparkReporter(path);

        reporter.config().setReportName("StoreQA Report");
        reporter.config().setDocumentTitle("Automation Results");

        extentReports = new ExtentReports();

        extentReports.attachReporter(reporter);

        return extentReports;
    }
}