package com.appium.TestUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	static ExtentReports extent;	//same as below usage for static
	
	public static ExtentReports config() {  //static will provide access to the class level hence to use it in  listeners class
		//ExtentReports,ExtentSparkReporter
		
		String path=System.getProperty("user.dir")+"\\results\\index.html";  //file path
		ExtentSparkReporter reporter= new ExtentSparkReporter(path);  		 
		reporter.config().setDocumentTitle("Test Results");
		reporter.config().setReportName("Automation Results");
		
		 extent = new ExtentReports();										
		 extent.attachReporter(reporter); //this will actually sends data to html report
		 extent.setSystemInfo("Tester", "Rajashekar");
		return extent;
		}
}
