package Script;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import pom.pom1;

public class Script1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		pom1.searchbox(driver).sendKeys("world");
		driver.manage().timeouts().implicitlyWait(100,TimeUnit.SECONDS);
		pom1.searchclick(driver).click();
		Thread.sleep(20000);
		driver.close();
		
	}

}
