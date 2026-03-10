package TESTNG_PRGRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Multiple_url {

	WebDriver driver1,driver2,driver3,driver4 ;
	
	@Test
	public void googleOpen() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		driver1 = new ChromeDriver();
		driver1.get("https://www.google.com/");
		Thread.sleep(2000);
		driver1.close();
	}
	@Test
	
	public void googleminimize() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		driver2 = new ChromeDriver();
		driver2.get("https://www.saucedemo.com/");
		driver2.manage().window().maximize();
		Thread.sleep(3000);
		driver2.close();
	}
	
	@Test
	public void navigateback() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver3 = new ChromeDriver();
		driver3.get("https://www.google.com/");
		driver3.navigate().to("https://www.saucedemo.com/");
		driver3.navigate().back();
		driver3.navigate().forward();
		Thread.sleep(2000);
		driver3.close();
		
	}
			@Test
			public void login() throws InterruptedException {
				WebDriverManager.chromedriver().setup();
				driver4 = new ChromeDriver();
				driver4.get("https://www.saucedemo.com/");
				driver4.findElement(By.name("user-name")).sendKeys("standard_user");
				driver4.findElement(By.name("password")).sendKeys("secret_sauce");
				driver4.findElement(By.name("login-button")).click();
				Thread.sleep(3000);
				driver4.close();
			}
		
		
	
			
	}
	
	

