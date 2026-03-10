package Selinium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Web_element_radiobutton_checkboxes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver= new ChromeDriver ();
driver.get("https://demo.guru99.com/test/radio.html");
WebElement radio1 = driver.findElement(By.id("vfb-7-1"));
WebElement radio2 = driver.findElement(By.id("vfb-7-2"));
radio1.click();
System.out.println("Radio button 1 selected");
radio2.click();
System.out.println("Radio button 2 selected");
WebElement checkbox1 = driver.findElement(By.id("vfb-6-0"));
WebElement checkbox2 = driver.findElement(By.id("vfb-6-1"));
checkbox2.click();
if (checkbox2.isSelected())
{System.out.println("check box2 got selected");

}
else{ System.out.println("check box is not slected ");
}}}


