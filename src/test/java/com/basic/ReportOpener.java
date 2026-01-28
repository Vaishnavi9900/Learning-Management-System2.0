package com.basic;

import java.awt.Desktop;
import java.io.File;

public class ReportOpener
	{
		public static void openReport() {
	        try {
	            File report = new File(ExtentManager.getReportPath());

	            if (report.exists()) {
	                Desktop.getDesktop().browse(report.toURI());
	            }
	        } catch (Exception e) {
	            System.out.println("Could not auto-open Extent report");
	        }
	    }
	}
