package api.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

//adding report
public class ExtentManager {

    public static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter sparkReporter =
            		new ExtentSparkReporter("ExtentReport/ExtentReport.html");

            sparkReporter.config().setReportName("Simple Books API Automation Report");

            sparkReporter.config().setDocumentTitle("API Test Report");

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Tester", "Manikandan");

            extent.setSystemInfo("Framework", "REST Assured + TestNG");

        }

        return extent;
    }
}