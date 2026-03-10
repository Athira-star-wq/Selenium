package TESTNG_PRGRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Project3_mobile {

	
	WebDriver driver;
	
	@Test 
	public void openlink(){
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("http://live.techpanda.org/");
		driver.findElement(By.xpath("//a[text()='Mobile']")).click();
		driver.findElement(By.xpath("//*[@id=\"top\"]/body/div/div/div[2]/div/div[2]/div[1]/div[3]/ul/li[1]/div/div[3]/button/span/span")).click();
		driver.findElement(By.xpath("//input[@title='Qty']")).clear();
		driver.findElement(By.xpath("//input[@title='Qty']")).sendKeys("1000");
		driver.findElement(By.xpath("//span[text()='Update']")).click();
		driver.findElement(By.xpath("//span[text()='Empty Cart']")).click();
		driver.findElement(By.xpath("//span[text()='Empty Cart']")).clear();
		driver.quit();
		
		
		
		
	}
}
