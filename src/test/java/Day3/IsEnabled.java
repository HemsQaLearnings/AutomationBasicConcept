package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled {

	public static void main(String[] args) throws InterruptedException {

		//Launch the browser
		WebDriver driver = new ChromeDriver();
		//browser to maximize
		driver.manage().window().maximize();
		
		//pass url
		driver.get("https://demoapps.qspiders.com/ui/button?sublist=0");
		Thread.sleep(2000);
		
		WebElement yes_button = driver.findElement(By.xpath("//button[@id='btn']"));
		Thread.sleep(2000);
		if(yes_button.isEnabled())
		{
			System.out.println("yes it is enabled");
			yes_button.click();
			Thread.sleep(3000);
		}else
		{
			System.out.println("NO it is not enabled");
		}
		driver.quit();
	}

}
