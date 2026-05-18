package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getReportInstance() {

        if (extent == null) {

            File reportFolder = new File("reports");

            if (!reportFolder.exists()) {
                reportFolder.mkdir();
            }

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter("reports/AdminPanelReport.html");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project Name", "AdminPanel Automation Framework");
            extent.setSystemInfo("Tester", "Ragavi");
            extent.setSystemInfo("Tool", "Selenium Java TestNG");
        }

        return extent;
    }
}