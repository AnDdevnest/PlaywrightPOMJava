package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//Used to show reports
public class ExtentMng {
	
	private static ExtentReports extent;
	
	public static ExtentReports getInstance() {
		if (extent==null) {
			ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/EventSummaryReport.html");
			extent =new ExtentReports();
			extent.attachReporter(reporter);
			
		}
		
		return extent;
	}

}
