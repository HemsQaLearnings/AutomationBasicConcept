package Handle_PopUPs;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileDownload_popup {

	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(8000);

		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//section[contains(text(),'Download')]")).click();
		Thread.sleep(2000);

		driver.findElement(By.id("writeArea")).sendKeys("Msg is Passed");
		Thread.sleep(2000);

		WebElement download_btn = driver.findElement(By.id("downloadButton"));

		Actions act = new Actions(driver);
		act.contextClick(download_btn).perform();
		Thread.sleep(4000);

		Robot rbt = new Robot(); // we use robot class for download file

		rbt.keyPress(KeyEvent.VK_RIGHT);
		Thread.sleep(2000);

		rbt.keyRelease(KeyEvent.VK_RIGHT);

		for (int i = 1; i <= 3; i++) {
			rbt.keyPress(KeyEvent.VK_DOWN);
			Thread.sleep(1000);
			rbt.keyRelease(KeyEvent.VK_DOWN);
		}
	

		for (int i = 1; i <= 2; i++) {
			rbt.keyPress(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			rbt.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
		}

		rbt.keyPress(KeyEvent.VK_LEFT);

		Thread.sleep(3000);
		rbt.keyRelease(KeyEvent.VK_LEFT);

		rbt.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(4000);
		rbt.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		// driver.quit();

	}

}
