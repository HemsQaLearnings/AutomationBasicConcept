package ChildBrowser_popup;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class multiplebrowser_popup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
	

		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		Thread.sleep(2000);

		driver.findElement(By.id("browserLink1")).click();
		Thread.sleep(4000);

		String Parent_id = driver.getWindowHandle();
		System.out.println("This is a Parent id : " + Parent_id); //parent id
		Thread.sleep(2000);

		Set<String> all_id = driver.getWindowHandles(); //both the id's we have to fetch
		Thread.sleep(2000);
		// Since, we have Multiple elements, We have to fetch 1 by 1 so we go for
		// foreach-Loop

		
		  for (String id : all_id) 
		  {
		  
		  System.out.println(id); // it will print both parent and child ids
		  }
		 
		
		for(String id:all_id)
		{
			driver.switchTo().window(id);
			String currentUrl = driver.getCurrentUrl();
			System.out.println(currentUrl);
		}
		driver.findElement(By.id("email")).sendKeys("hi Students");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("hi password");
		Thread.sleep(2000);
		
		driver.close();
		
		Thread.sleep(2000);
		//close parent browser 
		driver.switchTo().window(Parent_id);
		Thread.sleep(2000);
		driver.quit();
	}

}
