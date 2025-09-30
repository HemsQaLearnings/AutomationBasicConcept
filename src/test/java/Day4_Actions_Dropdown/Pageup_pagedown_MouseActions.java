package Day4_Actions_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Pageup_pagedown_MouseActions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();
		
	
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		//Right click on mobile major tab
		WebElement mobiletab = driver.findElement(By.xpath("//a[text()='Mobiles']"));
		Thread.sleep(2000);
		
		Actions act=new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(1000);
		act.sendKeys(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		act.sendKeys(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		
		//rightclick now on mobile major tab
		act.contextClick(mobiletab).perform();
		Thread.sleep(4000);
		
		
		
		driver.quit();
		
	}

}
