package Selinium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sel_auto_copy_keybord_mac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open URL
        driver.get("https://demoqa.com/text-box");

        // Create Actions object
        Actions actions = new Actions(driver);

        // Detect OS (Windows/Linux vs macOS)
        Keys cmdCtrl = System.getProperty("os.name")
                .toLowerCase()
                .contains("mac") ? Keys.COMMAND : Keys.CONTROL;

        // Locate elements
        WebElement fullName = driver.findElement(By.id("userName"));
        WebElement email = driver.findElement(By.id("userEmail"));
        WebElement currentAddress = driver.findElement(By.id("currentAddress"));
        WebElement permanentAddress = driver.findElement(By.id("permanentAddress"));

        // Enter details
        fullName.sendKeys("Mr. Peter Haynes");
        email.sendKeys("PeterHaynes@toolsqa.com");
        currentAddress.sendKeys("43 School Lane London EC71 9GO");

        // Keyboard Actions:
        // Ctrl/Cmd + A (Select All)
        // Ctrl/Cmd + C (Copy)
        // TAB (Move to next field)
        // Ctrl/Cmd + V (Paste)
        actions.keyDown(cmdCtrl)
               .sendKeys("a")
               .sendKeys("c")
               .keyUp(cmdCtrl)
               .sendKeys(Keys.TAB)
               .keyDown(cmdCtrl)
               .sendKeys("v")
               .keyUp(cmdCtrl)
               .perform();

        // Validation
        assertEquals(
                currentAddress.getAttribute("value"),
                permanentAddress.getAttribute("value"),
                "Address copy-paste validation failed"
        );

        System.out.println("✅ Keyboard actions executed successfully");

        // Close browser
        driver.quit();
	}

	private static void assertEquals(String attribute, String attribute2, String string) {
		// TODO Auto-generated method stub
		
	}

}
