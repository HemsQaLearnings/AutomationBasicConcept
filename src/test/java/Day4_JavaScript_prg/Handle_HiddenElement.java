package Day4_JavaScript_prg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_HiddenElement {

	public static void main(String[] args) throws InterruptedException {
		
		// TODO Auto-generated method stub
				WebDriver driver = new ChromeDriver();
				
				driver.manage().window().maximize();
				
				driver.get("https://www.flipkart.com/");
				Thread.sleep(2000);
				
				//search for mobile in search text field in 
				driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("mobiles");
				Thread.sleep(4000);
				//select opp mobile option
				WebElement under_50k = driver.findElement(By.xpath("//div[contains(text(),'oppo mobile 5g')]"));
				Thread.sleep(3000);
				
				JavascriptExecutor js=(JavascriptExecutor)driver;
				js.executeScript("arguments[0].click();", under_50k);
				Thread.sleep(5000);
				driver.quit();
	}

}
