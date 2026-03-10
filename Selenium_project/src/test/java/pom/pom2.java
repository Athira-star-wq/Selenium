package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom2 {
	public static WebElement username(WebDriver driver) {
		WebElement web = driver.findElement(By.xpath("//input[@name='user-name']"));
		return web;
		
		
	}
	
	public static WebElement pwd(WebDriver driver) {
		WebElement web = driver.findElement(By.xpath("//input[@name='password']"));
		return web;
	}

	public static WebElement login(WebDriver driver) {
		WebElement web = driver.findElement(By.xpath("//input[@name='login-button']"));
		return web;
	}
}
