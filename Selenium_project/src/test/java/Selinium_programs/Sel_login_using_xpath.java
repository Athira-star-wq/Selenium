package Selinium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sel_login_using_xpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
driver.get("https://demo.guru99.com/V4/index.php");
driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("mngr26593");
driver.findElement(By.xpath("//input[@name='password']")).sendKeys("12!@");
driver.findElement(By.xpath("//input[@value='LOGIN']")).click();
Thread.sleep(5000);
driver.close();

	}

}
