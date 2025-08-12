package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            createInstance();
        }
        return extent;
    }

    private static ExtentReports createInstance() {
        // Store inside TestNG's test-output folder
        String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReports/ExtentReport.html";

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setDocumentTitle("Automation Test Report");
        spark.config().setReportName("BSTACKDEMO Test Execution Report");
        spark.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(spark);

        // Add environment info to the report
        extent.setSystemInfo("Project", "BSTACKDEMO");
        extent.setSystemInfo("Tester", "Pooja");
        extent.setSystemInfo("Browser", "Chrome");

        return extent;
    }
}
