package mavenproject;

import java.time.Duration;
import javax.swing.JFrame;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowsHandling {

	public static void main(String[] args)throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","D:\\Selenium ChromeDriver\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://ttbilling.in/laundry/index.php");
        driver.manage().window().maximize();
			
        String oldwin=driver.getWindowHandle();
        WebElement fb=driver.findElement(By.xpath("/html/body/div[1]/section[8]/div[4]/div/div/div[1]/div/div[2]/ul/li[1]/a"));
        fb.click();
        
        Set <String> Newwin=driver.getWindowHandles();
        
        for (String Nstring : Newwin) {
        	driver.switchTo().window(Nstring);
			
		}
       
        //driver.switchTo().frame(0);
        WebElement x=driver.findElement(By.xpath("//*[@id=\"react-root\"]/div/div/div[2]/main/div/div/div[1]/div/div/div[3]/a"));
        x.click();
        
        WebElement name= driver.findElement(By.xpath("//*[@id=\"layers\"]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div/div[2]/div[1]"));
        name.sendKeys("alan");
        
        WebElement email= driver.findElement(By.xpath("//*[@id=\"layers\"]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div/div[2]/div[2]/label/div/div[2]/div/input"));
        email.sendKeys("test@gmail.com");
        
        WebElement month= driver.findElement(By.xpath("//*[@id=\"SELECTOR_1\"]"));
        month.sendKeys("May");
        
        WebElement day= driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div/div[2]/div[3]/div[3]/div/div[2]/select"));
        day.sendKeys("15");
        
        WebElement year=driver.findElement(By.id("SELECTOR_3"));
        
        Select select=new Select(year);
        select.selectByValue("1999");
        
        WebElement button=driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div[2]/div/div/div/button"));
        button.click();
        
        System.out.println("Program rum successfully");
        
        
		}
		
}		
		
		
		
		
		
