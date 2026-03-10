package Selinium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sel_doubleclick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
driver.get("https://www.browserstack.com/");
Actions actions = new Actions(driver);
WebElement Freetrial = driver.findElement(By.xpath("//span[text()='Free Trial']"));
actions.doubleClick(Freetrial).perform();
Thread.sleep(3000);
driver.quit();


	}

}
