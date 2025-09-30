package Day4_Actions_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Resize_mouseAction {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://jqueryui.com/resizable/");
		Thread.sleep(2000);
		//iframe this concept you will learn once I teach frames
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(frame1);
		Thread.sleep(2000);
		WebElement resize = driver.findElement(By.xpath("//div[@id='resizable']/div[3]"));
		Thread.sleep(2000);
		
		Actions act=new Actions(driver);
		act.clickAndHold(resize).moveByOffset(90, 90).perform();
		Thread.sleep(3000);
		driver.quit();

		
	}

}
