package TESTNG_PRGRM;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actual_expected_project {

	public String baseUrl ="https://www.saucedemo.com/";
	public WebDriver driver;
	
	@BeforeTest
	public void launchBrowser() {
		System.out.println("launching chrome browser");
		driver = new ChromeDriver();
		driver.get(baseUrl);
		
	}
	@Test
	public void verifyLoginlogo() {
		String expectedLoginTitle = "Swag Labs";
		String actualLoginTitle = driver.getTitle();
		Assert.assertEquals(expectedLoginTitle, actualLoginTitle);
	}
	
		@Test
		public void verifyHomepageTitleAfterLogin() {
			driver.findElement(By.name("user-name")).sendKeys("");
			driver.findElement(By.name("password")).sendKeys("");
			driver.findElement(By.name("login-button")).click();
			String expectedHomepageTitle = "Swag Labs";
			String actualHomepageTitle = driver.getTitle();
			Assert.assertEquals(expectedHomepageTitle, actualHomepageTitle);
			
		}
		
	}
	@AfterTest
	public void terminateBrowser() {
		driver.close();
		
	
	
		
		
		
	}
	
}
