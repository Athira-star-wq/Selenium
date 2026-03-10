package Selinium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sendkeys_login {

	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
driver.get("https://demo.guru99.com/V4/index.php");
driver.findElement(By.name("uid")).sendKeys("mngr26593");
driver.findElement(By.name("password")).sendKeys("12!@");
driver.findElement(By.name("btnLogin")).click();
Thread.sleep(2000);
driver.close();
	}

}