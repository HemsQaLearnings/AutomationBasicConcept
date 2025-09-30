package Day5_Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FrameTobeAvailable_EW {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get(
				"file:///C:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/Frames.html");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.findElement(By.id("email")).sendKeys("hi");

		driver.findElement(By.id("username")).sendKeys("hi");

		WebElement frame = driver.findElement(By.xpath("//iframe[@id='frameid']"));
		
		/*
		 * WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='frameid']"));
		 * 
		 * wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frame1));
		 */

		driver.switchTo().frame(frame);
		
		driver.findElement(By.id("email")).sendKeys("hi");
		// Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("hi");
		// Thread.sleep(2000);

		driver.findElement(By.id("password")).sendKeys("hi");
		// Thread.sleep(4000);

		driver.switchTo().parentFrame();

		// driver.switchTo().defaultContent();

		driver.findElement(By.id("password")).sendKeys("hi");
		Thread.sleep(2000);

		driver.quit();
	}

}
