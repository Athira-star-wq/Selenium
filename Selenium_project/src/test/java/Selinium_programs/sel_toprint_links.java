package Selinium_programs;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sel_toprint_links {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
driver.get("https://omayo.blogspot.com/%22");

driver.manage().window().fullscreen();
List <WebElement> allLinks= driver.findElements(By.tagName("a"));
int a=allLinks.size();
System.out.println(a);
for (WebElement link:allLinks) {
	System.out.println(link.getText());
}
	}

}
