package Handle_PopUPs;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class NotificationPopups {

	public static void main(String[] args) throws InterruptedException, AWTException {
		//create an object for Options for specific browser
		
		//ChromeOptions options=new ChromeOptions();
		//options.addArguments("--disable-notifications","--start-maximized");
		
		FirefoxOptions options=new FirefoxOptions();
		options.addPreference("dom.webnotificaitons.enabled",false);
		
		
	//	WebDriver driver = new ChromeDriver(options);
		WebDriver driver = new FirefoxDriver(options);
		Thread.sleep(1000);
		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(8000);
		
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//section[text()='Notifications']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.id("browNotButton")).click();
		Thread.sleep(8000);	
		
		
		/*
		 * //1st handle the pop-up and perform the actions on application
		 * 
		 * Robot rbt=new Robot();
		 * 
		 * for(int i=0;i<3;i++) { rbt.keyPress(KeyEvent.VK_TAB); Thread.sleep(2000);
		 * rbt.keyRelease(KeyEvent.VK_TAB); Thread.sleep(2000); }
		 * rbt.keyPress(KeyEvent.VK_ENTER); rbt.keyRelease(KeyEvent.VK_ENTER);
		 * Thread.sleep(4000);
		 */
		 	
		driver.quit();
	}	

}
