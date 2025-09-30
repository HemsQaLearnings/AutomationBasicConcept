package Day4_Actions_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class doubleClick_mouseAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();
		
	
		driver.get("https://demoapps.qspiders.com/ui/mouseHover?sublist=0");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Enter Password']")).sendKeys("now double click");
		Thread.sleep(2000);
		WebElement eyesymbol = driver.findElement(By.xpath("//img[@class='w-6 h-6 mt-4 absolute ml-72 cursor-pointer']"));
		
		Actions act=new Actions(driver);
		act.doubleClick(eyesymbol).perform();
		
		Thread.sleep(2000);
		
		act.click().perform();
		Thread.sleep(2000);
		driver.quit();
	}

}
