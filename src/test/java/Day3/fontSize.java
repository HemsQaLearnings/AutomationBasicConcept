package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fontSize {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		WebElement kannda_tooltip = driver.findElement(By.xpath("//a[contains(text(),'ಕನ್ನಡ')]"));
		
		String tooltip_size = kannda_tooltip.getCssValue("font-size");
		
		String cssValue = kannda_tooltip.getCssValue("font-family");
		
		Thread.sleep(2000);
		System.out.println(tooltip_size);
		System.out.println(cssValue);
		driver.quit();
	}

}
