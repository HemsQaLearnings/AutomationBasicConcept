package Handle_PopUPs;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class handle_Alert_Popup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demoqa.com/alerts");
		Thread.sleep(2000);
		
		driver.findElement(By.id("alertButton")).click();
		Thread.sleep(2000);
		
		Alert alert = driver.switchTo().alert();
		Thread.sleep(2000);
		alert.accept();
		Thread.sleep(2000);
		
		driver.findElement(By.id("confirmButton")).click();
		Thread.sleep(2000);
		Alert alert1 = driver.switchTo().alert();
		alert1.dismiss(); //dismiss or cancel the popup
		Thread.sleep(2000);
		
		driver.findElement(By.id("promtButton")).click();
		Thread.sleep(2000);
		Alert alert2 = driver.switchTo().alert();
		alert2.sendKeys("I am typing in alert box");
		Thread.sleep(8000);
		String text = alert2.getText();
		System.out.println(text);
		Thread.sleep(4000);
		alert2.accept();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
