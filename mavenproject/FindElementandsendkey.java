package mavenproject;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementandsendkey {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","D:\\Selenium ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://thanvitechnologies.com/contact.php");
		driver.manage().window().maximize();
		//find element
		
		WebElement namecomponent=driver.findElement(By.id("nameInput"));
		namecomponent.sendKeys("Alan k");
		
		WebElement emailcomponent=driver.findElement(By.id("email"));
		emailcomponent.sendKeys("test@gmail.com");
		
		WebElement mobilecomponent=driver.findElement(By.id("mobileInput"));	
		mobilecomponent.sendKeys("9876543211");
		
		WebElement messagecomponent=driver.findElement(By.id("myTextarea"));
		messagecomponent.sendKeys("This is my first automation");
		
		WebElement captchacomponent=driver.findElement(By.id("captchaInput"));
		captchacomponent.sendKeys("Rv494Y");
		
		WebElement submitbutton=driver.findElement(By.id("submit"));
		submitbutton.click();
		//80% pass remaining captcha work is pending
		Thread.sleep(3000);
		Alert alert=driver.switchTo().alert();
		alert.accept();
	}

}
