package TESTNG_PRGRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Priority_pgm {

	WebDriver driver;
	
	@Test(priority = 1, description = "In Step1")
	public void opengoogle() throws InterruptedException {
		
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
	driver.get("https://www.google.com/");
	Thread.sleep(3000);
	driver.close();
	
	}
	@Test(priority = 2, description = "In step2")
	public void login() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://smartlabs.co.in/medlab/demo/");
		driver.findElement(By.id("user_name")).sendKeys("demo");
		driver.findElement(By.id("password")).sendKeys("demo1212");
		driver.findElement(By.id("b_login")).click();
		Thread.sleep(3000);
		driver.close();
		
	}
}
