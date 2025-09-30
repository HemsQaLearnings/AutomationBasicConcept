package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class locators {

	public static void main(String[] args) throws InterruptedException {
		// Opening browser
				WebDriver driver = new EdgeDriver();

				Thread.sleep(2000);
				// Opening window tab in maximize mode
				driver.manage().window().maximize();
				Thread.sleep(2000);
				//get the url
				driver.get("file:///C:/Users/excel/OneDrive/Documents/Hemanth%20Folders/selenium%20Hemanth%20Note%20PPT/sampleHtmlcode1.html");
				
				//locator by id
				//driver.findElement(By.id("fname")).sendKeys("InstagramId : hemsqalearnings");
				//Thread.sleep(3000);
				
				//Locators by tagName
				driver.findElement(By.tagName("input")).sendKeys("hemsqalearnings");
				Thread.sleep(3000);
			
				//CLEAR THE TEXT FIELD
				driver.findElement(By.tagName("input")).clear();
				Thread.sleep(3000);
				
				//locator by name
				WebElement lname = driver.findElement(By.name("lname"));
				lname.sendKeys("LastName");
				Thread.sleep(3000);
			
				//Locators by ClassName
				driver.findElement(By.className("fname")).sendKeys("Azaad");
				Thread.sleep(3000);
			
				driver.findElement(By.tagName("button")).click();
				
				driver.quit();
	}

}
