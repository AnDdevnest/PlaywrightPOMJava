package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTestNew extends BaseTest {
	
	@Test
	public void loginTest1() {
	LoginPage test1 = new LoginPage(page);
	HomePage test2 = new HomePage(page);


	page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	test.info("Login Page loaded");
	test1.addUsername("Admin");
	test1.addPassword("admin123");
	test1.clickLoginButton();
	test.info("User has loged in to the system");
	page.waitForTimeout(3000);
	test2.clickAdminlink();
	test.info("User clicked the Admin page link");
	}
	
	@Test
	public void loginTest2() {
		
		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");
	}
	
	@Test
	public void loginTest3() {
		LoginPage test1 = new LoginPage(page);
		HomePage test2 = new HomePage(page);
			page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Login Page loaded");
		test1.addUsername("Admin");
		test1.addPassword("admin123aaa");
		test1.clickLoginButton();
		test.info("User Not logged in to the system");
		test2.clickAdminlink();
		test.info("Admin link test not availble");
	}

}
