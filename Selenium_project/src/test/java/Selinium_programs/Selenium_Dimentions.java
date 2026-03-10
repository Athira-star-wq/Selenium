package Selinium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Selenium_Dimentions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
driver.get("https://demo.guru99.com/V4/index.php");
org.openqa.selenium.Dimension dimen = driver.findElement(By.name("uid")).getSize();
System.out.println("Height"+dimen.height);
System.out.println("Width"+dimen.width);


	}

}
