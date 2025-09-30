package Day4_JavaScript_prg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class disabledElement_js {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/disabled_javascript.html");
		Thread.sleep(2000);
		
		
		  // first method 
			/*
			 * JavascriptExecutor js=(JavascriptExecutor)driver;
			 * js.executeScript("document.getElementById('text1').value='ABC'");
			 * Thread.sleep(5000);
			 */
		 
		 
		
		
		
		  //second method //find the element and store in ref-variable 
		
		WebElement disabled= driver.findElement(By.id("text1"));
		  
		  JavascriptExecutor js=(JavascriptExecutor)driver;
		  
		  js.executeScript("arguments[0].value='efg'",disabled); 
		  Thread.sleep(2000);
		  
		  driver.findElement(By.id("text2")).sendKeys("i am not disabled");
		  Thread.sleep(2000);
		 
		 
		driver.quit();
		}
		
		

}
