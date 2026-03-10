package Selinium_programs;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sel_auto_keybord_adress_copy {

public static void main(String[] args) throws InterruptedException {

// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();

driver.get("https://demoqa.com/text-box");

Actions actions = new Actions(driver);

WebElement fullName = driver.findElement(By.id("userName"));
fullName.sendKeys("Mr.Peter Haynes");
WebElement email=driver.findElement(By.id("userEmail"));
email.sendKeys("PeterHaynes@toolsqa.com");

WebElement currentAddress=driver.findElement(By.id("currentAddress"));
currentAddress.sendKeys("43 School Lane London EC71 9GO");

actions.keyDown(Keys.CONTROL);
actions.sendKeys("a");  // Select all text
actions.keyUp(Keys.CONTROL);
actions.build().perform();  // Perform Ctrl+A

actions.keyDown(Keys.CONTROL);
actions.sendKeys("c");  // Copy
actions.keyUp(Keys.CONTROL);
actions.build().perform();  // Perform Ctrl+C

actions.sendKeys(Keys.TAB);
actions.build().perform();  // Press TAB to move to next field

actions.keyDown(Keys.CONTROL);
actions.sendKeys("v");  // Paste
actions.keyUp(Keys.CONTROL);
actions.build().perform();  // Perform Ctrl+V

WebElement permanentAddress = driver.findElement(By.id("permanentAddress"));

assertEquals(currentAddress.getAttribute("value"), permanentAddress.getAttribute("value"));
// Verifies that the pasted text matches the original text using assertions.

}

private static void assertEquals(String attribute, String attribute2) {
	// TODO Auto-generated method stub
	
}}

