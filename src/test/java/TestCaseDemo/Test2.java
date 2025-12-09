package TestCaseDemo;

import Browser.browser;
import Pages.page1;
import Pages.page2;
import Excel.read;
import ScreenShot.capture;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.Reporter;

public class Test2 {
	@BeforeMethod
	public void open() throws Exception {
		browser.openBrowser();
	}

	@Test
	public void page1() throws Exception {
		browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		page1.click("Create Account");
		capture.screenShot("Link Selection");
		boolean result = page2.url().endsWith("FormName=user_detail");
		Assert.assertTrue(result);
		Reporter.log("TestCase2 URL Assertion Pass");
	}

	@AfterMethod
	public void close() {
		browser.closeBrowser();
	}
}
