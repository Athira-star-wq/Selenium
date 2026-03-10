package Selinium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Selenium_Test_attributes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();

		driver.get("https://en-gb.facebook.com/");

		String attribute = driver.findElement(By.name("email")).getAttribute("name");

		System.out.println("Attribute:" + attribute);

		String tagname=driver.findElement(By.name("email")).getTagName();

		System.out.println("tagname:" +tagname);
		}

		
		
	}


