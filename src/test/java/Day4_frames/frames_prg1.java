package Day4_frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frames_prg1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/secondary.html");
		Thread.sleep(2000);
		
		driver.findElement(By.id("email")).sendKeys("hi");
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("hi");
		Thread.sleep(2000);
		
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='frameid']"));
		Thread.sleep(2000);
	//syntax to move from 1 frame to another frame	
	driver.switchTo().frame("frameid");//index, id or address of the element
	
	driver.findElement(By.id("email")).sendKeys("hi");
	Thread.sleep(2000);
	driver.findElement(By.id("username")).sendKeys("hi");
	Thread.sleep(2000);
	
	driver.findElement(By.id("password")).sendKeys("hi");
	Thread.sleep(4000);
	
	//driver.switchTo().parentFrame();
	
	driver.switchTo().defaultContent();
	
	driver.findElement(By.id("password")).sendKeys("hi");
	Thread.sleep(4000);
		driver.quit();

	}

}
