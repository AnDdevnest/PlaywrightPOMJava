package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ExtentMng;
import utils.ScreenShots;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;
	

	@BeforeMethod
	public void setUp(Method method) {
		//For reporting setup  'Method method'
		extent =ExtentMng.getInstance();
		test   =extent.createTest(method.getName());  
		//For browser setup
		playwright = Playwright.create();
		browser = playwright.chromium().launch(
				new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		page = browser.newPage();
		page.setDefaultTimeout(4000);
		
	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		// Reporting close
		if(result.getStatus() == ITestResult.FAILURE) {
			test.fail(result.getThrowable());
		// Getting a screen image and adding it to the report
			String screenshotPath = ScreenShots.takeScreenshot(page, result.getName());
			System.out.println("Path for screenshot : "+screenshotPath);
			String projectPath = System.getProperty("user.dir");
			
			String absoluteScreenshotPath = projectPath+"/"+screenshotPath;
			System.out.println(" *** absoluteScreenshotPath : "+absoluteScreenshotPath);
		//	String screenshotPath = ScreenShots.takeScreenshot(page, result.getName());
			test.addScreenCaptureFromPath(absoluteScreenshotPath, "screenshot");
//			test.addScreenCaptureFromBase64String(absoluteScreenshotPath, "screenshot");
			/////End taking screen shot
		} else if(result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Test Passed");
		} else {
			test.skip("Test Skipped");
		}
		
		extent.flush();
		
		//Browser close
		if(browser != null) browser.close();
		if(playwright != null) playwright.close();
			
	}
}
