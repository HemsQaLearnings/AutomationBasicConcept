package Handle_PopUPs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus_HiddenDivisionPop {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		
		driver.get("https://www.redbus.in/");
		Thread.sleep(3000);
		
		//date icon
		driver.findElement(By.xpath("//i[@class='sc-cSHVUG NyvQv icon icon-datev2']")).click();

		
		// define the Month
				String month = "Sep 2025";
				int Date=21;
				
		while (true) 
		{
			String datepicker_text = driver.findElement(By.xpath("(//div[@class='DayNavigator__IconBlock-qj8jdz-2 iZpveD'])[2]")).getText();
			System.out.println(datepicker_text);
			System.out.println("************************************************");
			if (datepicker_text.contains(month)) 
			{
				driver.findElement(By.xpath("//span[text()='21']")).click();
				Thread.sleep(4000);
				break;
			} else {
				driver.findElement(By.xpath("//div[@class='DayNavigator__CalendarHeader-qj8jdz-1 fxvMrr']//div[3]//*[name()='svg']")).click();
				Thread.sleep(2000);
			}
		}
		driver.quit();

	}

}
