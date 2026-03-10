package TESTNG_PRGRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class homepageloginpage_comparison {

	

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
		
		
	
			driver.findElement(By.name("user-name")).sendKeys("standard_user");
			driver.findElement(By.name("password")).sendKeys("secret_sauce");
			driver.findElement(By.name("login-button")).click();
			
			String actualText = "Swag Labs";
			String expectedText = driver.findElement(By.xpath("//div[text()='Swag Labs']")).getText();
			Assert.assertEquals(actualText, expectedText);
				
			
		}
		
	
	@AfterTest
	public void terminateBrowser() {
		driver.close();
		
	
	
		
		
		
	}
	
}


