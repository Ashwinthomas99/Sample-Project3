package mavenproject;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SecondPro {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
     System.setProperty("webdriver.chrome.driver", "D:\\Selenium ChromeDriver\\chromedriver-win64\\chromedriver.exe");
     WebDriver driver = new ChromeDriver();
     driver.get("https://www.youtube.com/");
     
	//Find element and enter process
     
     String OldWindow=driver.getWindowHandle();	
     
     WebElement searchbar=driver.findElement(By.name("search_query"));
     searchbar.sendKeys("pathikichu"+Keys.ENTER);
     System.out.println("program run successfully");
     
     
    WebElement video=driver.findElement(By.xpath("/html/body/ytd-app/div[1]/ytd-page-manager/ytd-search/div[1]/ytd-two-column-search-results-renderer/div/ytd-section-list-renderer/div[2]/ytd-item-section-renderer/div[3]/ytd-video-renderer[1]/div[1]/ytd-thumbnail/a/yt-image/img"));
    video.click();
		
	
     
     
 
     
	}

}
