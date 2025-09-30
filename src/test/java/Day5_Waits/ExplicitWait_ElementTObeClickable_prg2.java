package Day5_Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait_ElementTObeClickable_prg2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Alerts.html");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	//	WebElement close_btn = driver.findElement(By.xpath("//button[@class='btn btn-danger']"));

		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='btn btn-danger']"))).click();
	//Thread.sleep(3000);
	

		driver.quit();

	}

}
