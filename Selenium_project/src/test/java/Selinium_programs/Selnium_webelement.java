package Selinium_programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Selnium_webelement {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
driver.get("https://demo.guru99.com/V4/index.php");
String title = driver.getTitle();
System.out.println("the title of the page is :"+title);
String currentURL = driver.getCurrentUrl();
System.out.println("the URL of the page is "+ currentURL);
String pageSource = driver.getPageSource();
System.out.println("the source code of the page is :"+pageSource );
Thread.sleep(30000);
driver.close();


		
		
		
	}

}
