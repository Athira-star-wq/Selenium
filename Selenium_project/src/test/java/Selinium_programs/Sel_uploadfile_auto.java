package Selinium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sel_uploadfile_auto {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
driver.get("https://the-internet.herokuapp.com/upload");
String filePath = "/Users/athirapa144gmail.com/Desktop/Automation testing class/Testing Note1.pptx";
driver.findElement(By.id("file-upload")).sendKeys(filePath);
driver.findElement(By.id("file-submit")).click();
String text = driver.findElement(By.tagName("h3")).getText();
System.out.println(" Status "+ text);
Thread.sleep(7000);
driver.close();

	}

}
