package mavenproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstPro {
    public static void main(String[] args) {
        // Set the system property for ChromeDriver
        System.setProperty("webdriver.chrome.driver", "D:\\Selenium ChromeDriver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        // Initialize the WebDriver (ChromeDriver in this case)
        WebDriver driver = new ChromeDriver();

        // Open a website (example: Google)
        driver.get("https://traditionalgroceries.com");

        // Close the browser after some time
        try {
            Thread.sleep(5000); // Sleep for 5 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.quit(); // Close the browser
    }
}

