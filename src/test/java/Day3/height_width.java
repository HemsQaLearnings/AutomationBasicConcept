package Day3;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class height_width {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///C:/Users/excel/Downloads/Html%20files-20250929T093304Z-1-001/Html%20files/Single_and_Multiple_dropdown.html");
		Thread.sleep(2000);

		WebElement drp = driver.findElement(By.id("dropdown2"));
		
		Select select = new Select(drp);
		
		select.selectByIndex(0);
		
		if(select.isMultiple())
		{
			select.selectByIndex(0);
			select.selectByValue("C");//kajol
			select.selectByVisibleText("Anushka");
			
			Thread.sleep(2000);
			select.selectByValue("D");
			
			select.deselectByValue("C");
			Thread.sleep(2000);
			select.deselectByValue("D");
		}
		else {
			
			select.selectByValue("E");
			Thread.sleep(2000);
		}

		driver.quit();
	}

}
