package play_song;

import org.openqa.selenium.WebDriver;

import pom.pom3;

public class song {

	public static void song (WebDriver driver) {
		pom3.searchbar(driver).sendKeys("eppadi vanthayo song");
	
		pom3.searchbaricon(driver).click();
		
		pom3.tumbnail(driver).click();
		
	}
}
