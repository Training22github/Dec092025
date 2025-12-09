package TestCaseDemo;

import Browser.browser;
import Pages.page1;
import ScreenShot.capture;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Test1{
	@BeforeMethod
	public void open() throws Exception
	{
		browser.openBrowser();
	}
	@Test
	public void verification() throws Exception
	{
		browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		capture.screenShot("Home Page");
		boolean result = page1.title().contains("Rediff.com");
		Assert.assertTrue(result);
		Reporter.log("TestCase1 Title Assertion Pass");
	}
	@AfterMethod
	public void close()
	{
		browser.closeBrowser();
	}
}
