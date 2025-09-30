package Day4_frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrame {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui/frames/nested?sublist=1");
		Thread.sleep(5000);
		
		WebElement iframe1 = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
		Thread.sleep(2000);
		
		driver.switchTo().frame(iframe1);
		Thread.sleep(2000);
		
		WebElement login = driver.findElement(By.xpath("//section[@class='main_form_container']/div[2]/iframe"));
		Thread.sleep(2000);
		driver.switchTo().frame(login);
		
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		Thread.sleep(2000);
		driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
		
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(4000);
		
		//driver.quit();

	}

}
