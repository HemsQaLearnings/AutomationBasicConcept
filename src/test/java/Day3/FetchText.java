package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchText {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		//WebElement message = driver.findElement(By.xpath("//h2[@class='_8eso']"));
		
		String get_text = driver.findElement(By.xpath("//h2[@class='_8eso']")).getText();
		Thread.sleep(2000);
		System.out.println(get_text);
		driver.quit();
	}
}
