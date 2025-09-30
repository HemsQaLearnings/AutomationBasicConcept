package Day4_Actions_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Action_DragAndDrop_task2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();
		
	
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html#google_vignette");
		Thread.sleep(2000);
		WebElement madrid = driver.findElement(By.xpath("(//div[text()='Madrid'])[2]"));
		Thread.sleep(2000);
		WebElement spain = driver.findElement(By.xpath("//div[@id='box107']"));
		Thread.sleep(2000);
		
		Actions act=new Actions(driver);
		
		act.dragAndDrop(madrid, spain).perform();
		Thread.sleep(2000);
		
		
		driver.quit();
	}

}
