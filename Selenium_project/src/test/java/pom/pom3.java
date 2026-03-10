package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom3 {
public static WebElement searchbar(WebDriver driver) {
	WebElement web = driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/div[1]/div/form/input"));
	return web;
	
}
public static WebElement searchbaricon(WebDriver driver) {
	WebElement web = driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/div[1]/button/span/span/div"));
    return web;
}

public static WebElement tumbnail(WebDriver driver) {
	WebElement web = driver.findElement(By.xpath("//*[@id=\"video-title\"]/yt-formatted-string"));
	return web;
}}
