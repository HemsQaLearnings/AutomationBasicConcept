package Day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElements {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		Thread.sleep(2000);
		// Opening window tab in maximize mode
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//get the url
	//	driver.get("file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/sampleHtmlcode1.html");
		Thread.sleep(2000);
		driver.get("https://www.facebook.com");
		/*
		 * driver.findElement(By.tagName("input")).sendKeys("Ashish");
		 * Thread.sleep(4000);
		 * driver.findElement(By.tagName("input")).sendKeys("Balaji");
		 * Thread.sleep(4000); driver.findElement(By.tagName("button")).click();
		 * Thread.sleep(4000);
		 */
		
		/*
		 * WebElement ele = driver.findElement(By.tagName("input"));
		 * ele.sendKeys("FirstName"); Thread.sleep(2000); ele.clear();
		 * ele.sendKeys("LastName"); Thread.sleep(2000); ele.clear();
		 * ele.sendKeys("FatherName"); Thread.sleep(2000); ele.clear();
		 */
	
		
		  
		  List<WebElement>count_Tag = driver.findElements(By.tagName("button")); 
		  Thread.sleep(2000);
		  int size = count_Tag.size(); 
		  System.out.println(size);
		 
					 
			driver.quit();	
			
			
	}

}
