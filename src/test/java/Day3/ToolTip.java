package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToolTip {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		WebElement kannda_tootltip = driver.findElement(By.xpath("//a[contains(text(),'ಕನ್ನಡ')]"));
		
		String tooltip = kannda_tootltip.getAttribute("title");
		String link = kannda_tootltip.getAttribute("href");
		
		System.out.println(tooltip);
		
		System.out.println(link);
		
		Thread.sleep(2000);
		driver.quit();
	}

}
