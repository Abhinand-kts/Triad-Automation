package Jiffy.TriadAutomation.Resources;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

    public static ExtentReports GetReportObject() {

        String path = System.getProperty("user.dir")
                + File.separator + "reports"
                + File.separator + "index.html";
        System.out.println("Report path: " + path);

        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setDocumentTitle("Test Reports");
        reporter.config().setReportName("Triad Automation testing");

        ExtentReports reports = new ExtentReports();
        reports.attachReporter(reporter);
        reports.setSystemInfo("Tester", "Abhinand");

        return reports;
    }
}
