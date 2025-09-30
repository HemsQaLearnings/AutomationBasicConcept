package Day4_Actions_Dropdown;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown_treeset {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		// Multiple dropdown wepage
		driver.get(
"file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/TwoMultiple_dropdowns.html");
		Thread.sleep(2000);
		// select dropdown
		WebElement drop_down = driver.findElement(By.id("dropdown"));
		
		WebElement drop_down2 = driver.findElement(By.id("dropdown2"));
		Thread.sleep(2000);
		
		Select sel = new Select(drop_down);
		
		Select sel2 = new Select(drop_down2);
		
			List<WebElement> options1 = sel.getOptions();
		
			List<WebElement> options2 = sel2.getOptions();
			
			for(WebElement dd1:options1) // row of 1sr dropdown
			{
				String text = dd1.getText();
				//System.out.println(text);
				Thread.sleep(1000);
				//System.out.println("----------------------------------------");
				for(WebElement dd2:options2)// row of 2nd dropdown
				{
					String text2 = dd2.getText();
					//System.out.println(text2);
					//System.out.println("----------------------------------------");
					
					if(text.equalsIgnoreCase(text2))
					{
						System.out.println("Duplicate are present"+ text+"=="+text2);
						System.out.println("----------------------------------------");
						Thread.sleep(2000);
					}
					
				}
				
			}
			Thread.sleep(2000);
			driver.quit();
	}

}
