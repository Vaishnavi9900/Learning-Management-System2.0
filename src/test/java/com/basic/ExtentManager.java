package com.basic;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager
	{

		private static ExtentReports extent;
	    private static String reportPath;
	    
	    public static ExtentReports getExtent() {

	    if (extent == null) {

            // 📅 Timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss")
                    .format(new Date());

            // 📁 Report directory
            String reportDir = System.getProperty("user.dir")
                    + File.separator + "TestReports"
                    + File.separator + "ExtentReports";
            // 🔥 Force-create folder
            File dir = new File(reportDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            
            // 🔹 Final report path
            reportPath = reportDir
                    + File.separator + "ExtentReport_" + timestamp + ".html";


            ExtentSparkReporter spark =
                    new ExtentSparkReporter(reportPath);

            spark.config().setReportName("API Automation Report");
            spark.config().setDocumentTitle("Rest Assured Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "LMS");
            extent.setSystemInfo("Tester", "Vaishnavi");
            extent.setSystemInfo("Executed On", timestamp);
        }
        return extent;
    }

    // 👇 expose path for auto-open
    public static String getReportPath() {
        return reportPath;
    }

	}
