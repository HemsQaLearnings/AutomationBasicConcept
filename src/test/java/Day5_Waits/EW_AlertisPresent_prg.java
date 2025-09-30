package Day5_Waits;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EW_AlertisPresent_prg {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
		wait.until(ExpectedConditions.alertIsPresent());
		
		
		
		
		driver.quit();

	}

}
