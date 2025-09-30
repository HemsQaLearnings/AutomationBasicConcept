package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
		Thread.sleep(3000);
		WebElement whatsapp_button = driver.findElement(By.xpath("//input[@id='domain2']"));
		//whatsapp_button.click();
		Thread.sleep(2000);
		if(whatsapp_button.isSelected())
		{
			System.out.println("yes it is Selected");
			
			Thread.sleep(2000);
		}else
		{
			System.out.println("NO it is not Selected");
		}
		driver.quit();

	}

}
