package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElement_codeImplementation {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();

		Thread.sleep(2000);
		// Opening window tab in maximize mode
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//get the url
		driver.get("file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/sampleHtmlcode1.html");
		//driver.get("file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/sampleHtmlcode1.html")
		Thread.sleep(2000);
		//to interact with the element
		driver.findElement(By.tagName("i")).sendKeys("Hemanth");
		Thread.sleep(3000);
		driver.findElement(By.tagName("input")).sendKeys("C");
		Thread.sleep(3000);
		driver.findElement(By.tagName("input")).sendKeys("Chandrashekar");
		Thread.sleep(3000);
		driver.findElement(By.tagName("button")).click();
		Thread.sleep(3000);
		driver.quit();
		
	}

}
