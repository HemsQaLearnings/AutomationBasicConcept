package Day5_Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitwait_prg1 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
	
		
		WebElement emailtextfield = driver.findElement(By.xpath("//input[@id='email']"));
		
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOf(emailtextfield)).sendKeys("It is visible");
		//Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("passwordd");
		//Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@name='login']")).submit(); //submit() method we use instead of click()
	//	Thread.sleep(3000);
		driver.quit();

	}

}
