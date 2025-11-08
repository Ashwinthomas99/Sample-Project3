package mavenproject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ecommerce {

	public static void main(String[] args) throws InterruptedException {
	     
			System.setProperty("webdriver.chrome.driver","D:\\Selenium ChromeDriver\\chromedriver-win64\\chromedriver.exe");
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.youtube.com");

            // Wait for the search bar to load
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.name("search_query")));

            // Type "carrom" in the search box and submit
            searchBox.sendKeys("carrom");
            searchBox.submit();

            // Wait for search results to load and click the first video link
            WebElement firstVideo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ytd-video-renderer[1]//a[@id='video-title']")));
            firstVideo.click();

            // Wait for the video to load and play (you can customize the wait time as per your need)
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.ytp-play-button"))).click();

            // Add a sleep here to let the video play for a few seconds
            Thread.sleep(10000); // Wait for 10 seconds, adjust as necessary
	        
	        
	        
		}

	}
