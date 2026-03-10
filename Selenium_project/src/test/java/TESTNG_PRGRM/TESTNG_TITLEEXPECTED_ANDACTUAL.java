package TESTNG_PRGRM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TESTNG_TITLEEXPECTED_ANDACTUAL {

	public String baseURL = "https://www.browserstack.com/";
	public WebDriver driver;
	@BeforeTest
	public void launchBrowser()
	{System.out.println("launching chrome browser");
	WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
	driver.get(baseURL);
	}
	@Test
	public void verifyHomepageTitle() {
		String expectedTitle = "Most Reliable App & Cross Browser Testing Platform | BrowserStack";
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle,expectedTitle);
	}
	@AfterTest
	public void terminateBrowser() {
		driver.close();

		}
	


}
