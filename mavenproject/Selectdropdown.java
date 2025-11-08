package mavenproject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selectdropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         System.setProperty("webdriver.chrome.driver","D:\\Selenium ChromeDriver\\chromedriver-win64\\chromedriver.exe");
         WebDriver driver = new ChromeDriver();
         driver.get("https://thanvitechnologies.com/career.php");
         
        WebElement name=driver.findElement(By.id("nameInput"));
        name.sendKeys("alan.k");
        
        WebElement email=driver.findElement(By.id("email"));
        email.sendKeys("test@gmail.com");
        
        WebElement mob=driver.findElement(By.id("mobileInput"));
        mob.sendKeys("999898989");
        
        WebElement designation=driver.findElement(By.id("designation"));
        
        Select designationbox=new Select(designation);
        
        designationbox.selectByIndex(4);
        designationbox.selectByValue("Senior Software Engineer");
        
        
        WebElement position=driver.findElement(By.id("position"));
         
        Select positionbox=new Select(position);
        positionbox.selectByIndex(4);
         
         
       
        }

}
