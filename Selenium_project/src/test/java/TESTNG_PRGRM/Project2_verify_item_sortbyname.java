package TESTNG_PRGRM;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Project2_verify_item_sortbyname {

	WebDriver driver;
	
	@Test
	public void clickonmobileandverifyitems() throws InterruptedException {
		
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
	driver.get("http://live.techpanda.org/");
	String actualloginTitle = driver.getTitle();
	String expectedloginTitle = "Home page";
	assertEquals(actualloginTitle,expectedloginTitle);
	System.out.println("The title of the page is :"+ driver.getTitle());
	driver.findElement(By.xpath("//*[@id=\"nav\"]/ol/li[1]/a")).click();
	String actualHomepageTitle = driver.getTitle();
	String expectedHomepageTitle = "Mobile";
	assertEquals(actualHomepageTitle,expectedHomepageTitle);
	Select dropdown = new Select(driver.findElement(By.cssSelector("body > div > div > div.main-container.col3-layout > div > div.col-wrapper > div.col-main > div.category-products > div.toolbar > div.sorter > div > select")));
	dropdown.selectByVisibleText("Name");
	Thread.sleep(5000);
	driver.close();
	

	
	}
}
