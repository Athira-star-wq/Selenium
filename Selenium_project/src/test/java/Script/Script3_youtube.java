package Script;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import play_song.song;

public class Script3_youtube {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
ChromeOptions options = new ChromeOptions();
driver.get("https://www.youtube.com/");
driver.manage().window().maximize();
song.song(driver);


	}

}
