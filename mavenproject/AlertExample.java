package mavenproject;

import java.sql.Driver;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","D:\\Selenium ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://thanvitechnologies.com/contact.php");
		driver.manage().window().maximize();
		
		//WebElement ourcompany=driver.findElement(By.xpath("/html/body/div[5]/div[2]/div[2]/div/ul/li[1]/a"));
		//ourcompany.click();
		
		//WebElement contact=driver.findElement(By.xpath("/html/body/div[5]/div[2]/div[2]/div/ul/li[1]/ul/li[3]/a"));
		//contact.click();
		
		WebElement namecomponent=driver.findElement(By.id("nameInput"));
		namecomponent.sendKeys("Alan k");
		Thread.sleep(3000);
		
		WebElement emailcomponent=driver.findElement(By.id("email"));
		emailcomponent.sendKeys("test@gmail.com");
		Thread.sleep(3000);
		
		WebElement mobilecomponent=driver.findElement(By.id("mobileInput"));	
		mobilecomponent.sendKeys("9876543211");
		Thread.sleep(3000);
		
		WebElement messagecomponent=driver.findElement(By.id("myTextarea"));
		messagecomponent.sendKeys("This is my first automation");
		Thread.sleep(3000);
		
		WebElement captchacomponent=driver.findElement(By.id("captchaInput"));
		captchacomponent.sendKeys("Rv494Y");
		Thread.sleep(3000);
		
		WebElement submitbutton=driver.findElement(By.id("submit"));
		submitbutton.click();
		Thread.sleep(3000);
		
		Alert alert= driver.switchTo().alert();
	    alert.accept();
	    System.out.println("Program run successfully");
	    
	}

}
