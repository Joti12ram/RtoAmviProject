package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest {

	@Test
	public void logintest1() {

		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		test.info("Adding username");
		loginpage.addUsername("Admin");

		test.info("Adding password");
		loginpage.addpassword("admin123");

		test.info("Clicking login button");
		loginpage.clickLoginButton();

		test.info("Checking homepage");
		homepage.clickTimeLink();

		test.info("all steps completed");

	}

	@Test
	public void logintest2() {

		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");
	}

	@Test
	public void logintest3() {

		LoginPage loginpage = new LoginPage(page);
		// HomePage homepage = new HomePage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		test.info("Adding username");
		loginpage.addUsername("Admin");

		test.info("Adding password");
		loginpage.addpassword("admin123");

		test.info("Clicking login button");
		loginpage.clickLoginButton();

		test.info("Checking homepage");
		// homepage.clickTimeLink();

		test.info("all steps completed");

	}

}
