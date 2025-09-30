package Day4_Actions_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass_prg1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();
		
	
		driver.get("https://www.flipkart.com/");
		Thread.sleep(7000);
		
		WebElement fashiontab = driver.findElement(By.xpath("//span[text()='Fashion']"));
		Thread.sleep(5000);
		Actions act=new Actions(driver);
		Thread.sleep(5000);
		act.moveToElement(fashiontab).click().perform();
		Thread.sleep(9000);
		
		WebElement men_footware = driver.findElement(By.xpath("//div[@class='_16rZTH']/descendant::a[4]"));
		Thread.sleep(6000);
		act.moveToElement(men_footware).click().perform();
		Thread.sleep(2000);
		
		driver.quit();
		
	}

}
