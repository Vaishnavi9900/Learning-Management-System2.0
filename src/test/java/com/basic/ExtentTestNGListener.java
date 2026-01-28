package com.basic;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestNGListener implements ITestListener
	{

		  private static ExtentReports extent = ExtentManager.getExtent();
		    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

		    @Override
		    public void onTestStart(ITestResult result) {
		        ExtentTest extentTest =
		            extent.createTest(result.getMethod().getMethodName());
		        test.set(extentTest);
		    }

		    @Override
		    public void onTestSuccess(ITestResult result) {
		        test.get().pass("Test Passed");
		    }

		    @Override
		    public void onTestFailure(ITestResult result) {
		        test.get().fail(result.getThrowable());
		    }

		    @Override
		    public void onFinish(ITestContext context) {
		        extent.flush();
		        ReportOpener.openReport(); 
		        System.out.println("Extent report generated at: "
		                + ExtentManager.getReportPath());
		    }

		    public static ExtentTest getTest() {
		        return test.get();
		    }
	}
