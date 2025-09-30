package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Partially_Dynamic_ELement {

	public static void main(String[] args) throws Throwable {
	

		WebDriver driver = new ChromeDriver();

		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Forgotten")).click();
		Thread.sleep(3000);
		driver.quit();
	}

}
