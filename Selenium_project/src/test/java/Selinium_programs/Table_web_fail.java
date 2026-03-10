package Selinium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Table_web_fail {

	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
driver.get("file:///Users/athiList144gmail.com/Desktop/table.html");

java.util.List<WebElement>allRows= driver.findElements(By.xpath("//tr"));
int totalRows = allRows.size();
System.out.println("total number of rows present in table is :"+ totalRows);

java.util.List<WebElement>allcolumns = driver.findElements(By.xpath("//th"));
int totalcolumns = allcolumns.size();
System.out.println("total number of columns present in table are:"+ totalcolumns);

java.util.List<WebElement>allcells=driver.findElements(By.xpath("//th|//td"));
int totalcells = allcells.size();
System.out.println("total number of cells present in table are:"+ totalcells);



int sum = 0;
int countnumbervalue = 0;
for (WebElement cell: allcells) {
	String cellvalue = cell.getText();
	try 	{
		int number = Integer.parseInt(cellvalue);
		System.out.println(""+number);
		countnumbervalue++;
		sum = sum+number ;
		
	}catch (Exception e) {
		
	
	}
}
System.out.println("The total number of numeric values are"+ countnumbervalue);
System.out.println("The sum of numeric values are  "+sum);

		
		
	}

}
