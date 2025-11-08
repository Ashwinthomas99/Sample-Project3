package mavenproject;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Set;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.ElementLocatorFactory;

public class PracHandling {

	public static void main(String[] args) throws IOException, InterruptedException, AWTException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","D:\\Selenium ChromeDriver\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
       /* driver.navigate().to("https://demo.automationtesting.in/Windows.html");

        String  oldwin=driver.getWindowHandle();
        WebElement  seperate=driver.findElement(By.xpath("//a[@href=\"#Seperate\"]"));
        seperate.click();
        WebElement clickbutton=driver.findElement(By.xpath("//button[@class=\"btn btn-primary\"]"));
        clickbutton.click();
		
        Set<String> newwin=driver.getWindowHandles();
		for (String string : newwin) {
			driver.switchTo().window(string);
		}
		
		WebElement sep=driver.findElement(By.xpath("//*[contains(text(),'Submit your talk')]"));
		sep.click();
		
		  Set<String> newwin1=driver.getWindowHandles();
			for (String string : newwin1) {
				driver.switchTo().window(string);
			}
		WebElement submit=driver.findElement(By.xpath("/html/body/div[3]/section/div/div/main/div/a[2]"));
		submit.click();
		
		if (submit.isEnabled()) {
			System.out.println("Mission success");
		} else {
         System.out.println("Mission failure");
		}
		
		 Set<String> newwin2=driver.getWindowHandles();
			for (String string : newwin2) {
				driver.switchTo().window(string);
			}
		
		Thread.sleep(3000);
		TakesScreenshot screen=(TakesScreenshot) driver;
		File image=screen.getScreenshotAs(OutputType.FILE);
		
		File file=new File("D://imageNew.png");
		FileHandler.copy(image, file);
		
		Robot robo=new Robot();
		Dimension  screensize=Toolkit.getDefaultToolkit().getScreenSize();
		Rectangle rec=new Rectangle(screensize);
		BufferedImage screenshot=robo.createScreenCapture(rec);
		
		File file1=new File("D://fullimage22.png");
		ImageIO.write(screenshot, "png", file1);*/
        
        driver.get("file:///C:/Users/Ashwin%20Thomas/OneDrive/Desktop/Ashwin/upload.html");
        WebElement button=driver.findElement(By.id("chooseFileBtn"));
		button.click();
		Thread.sleep(3000);
		StringSelection selection=new StringSelection("C:\\Users\\Ashwin Thomas\\Downloads\\https___pdfmyurl_com_faq.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
		
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		System.out.println("Program run successfully");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
