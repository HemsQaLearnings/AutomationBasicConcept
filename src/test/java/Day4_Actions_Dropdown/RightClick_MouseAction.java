package Day4_Actions_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick_MouseAction {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();
		
	
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		Thread.sleep(2000);


		WebElement circle = driver.findElement(By.id("circle"));
		Thread.sleep(3000);
		
		Actions act=new Actions(driver);
		act.clickAndHold(circle).perform();
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}
