package Day4_frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class default_frame {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(2000);
		
		WebElement iframe1 = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("hemsqalearings");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("password");
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		driver.quit();
	}

}
