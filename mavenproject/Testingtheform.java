package mavenproject;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ById;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Testingtheform {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","D:\\Selenium ChromeDriver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/thanv/OneDrive/Desktop/form1.html");
       
		WebElement name=driver.findElement(By.id("username"));
		name.sendKeys("Alan.K");
		Thread.sleep(5000);
		WebElement email=driver.findElement(By.id("email"));
		email.sendKeys("test@gmail.com");
		Thread.sleep(5000);
		
		WebElement sub=driver.findElement(By.id("password"));
		sub.sendKeys("teatalan");
		Thread.sleep(5000);
		
		WebElement pass=driver.findElement(By.name("password"));
		pass.sendKeys("teatalan");
		Thread.sleep(5000);
		
		//WebElement country=driver.findElement(By.id("country"));
		
		//Select countrybox= new Select(country);
		//countrybox.selectByIndex(4);
		
		//WebElement gender=driver.findElement(By.id("female"));
		//gender.click();
		
		WebElement gender=driver.findElement(By.xpath("//*[@id=\"male\"]"));
		gender.click();
		Thread.sleep(5000);
		WebElement button=driver.findElement(By.xpath("/html/body/div/form/button"));
		button.click();
		
	}

}
