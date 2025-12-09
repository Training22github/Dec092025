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

public class Test3 {
	@BeforeMethod
	public void open() throws Exception {
		browser.openBrowser();
	}

	@Test
	public void page2() throws Exception {
		browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		page1.click("Create Account");
		page2.fullName("Venkatesh");
		page2.mailId("vivek7983");
		page2.checkAvailability();
		capture.screenShot("Message");
		Assert.assertEquals(page2.message(), "Yippie! The ID you've chosen is available.");
		Reporter.log("TestCase3 Text Assertion Pass");
	}

	@AfterMethod
	public void close() {
		browser.closeBrowser();
	}

}
