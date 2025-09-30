package Day5_Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait_Synchronization {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
	
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("emai@email.com");
		
		
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("passwordd");

		
		driver.findElement(By.xpath("//button[@name='login']")).submit(); //submit() method we use instead of click()
		
		
		driver.quit();


	}

}
