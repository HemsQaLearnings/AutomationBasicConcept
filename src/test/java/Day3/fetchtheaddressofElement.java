package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fetchtheaddressofElement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		WebElement user_email = driver.findElement(By.xpath("//input[@id='email']"));
		Thread.sleep(2000);
		user_email.sendKeys("hemsqalearnings",Keys.TAB,"abcd@124",Keys.TAB,Keys.ENTER);
		Thread.sleep(2000);
		//user_email.sendKeys(Keys.ENTER);
		Thread.sleep(4000);
		driver.quit();
	}

}
