package Day4_Actions_Dropdown;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sort_dropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		// Multiple dropdown wepage
		driver.get(
				"file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/Multiple_dropdown.html");
		Thread.sleep(2000);
		// select dropdown
		WebElement drop_down = driver.findElement(By.id("dropdown"));
		Thread.sleep(2000);
		Select sel = new Select(drop_down);
		
			List<WebElement> options = sel.getOptions();
			//add this list in array list
			ArrayList<String> arr=new ArrayList<String>();
			for(WebElement get_opt:options)
			{
				String text = get_opt.getText();
				arr.add(text);
			}
			//we can use inbuilt method 
			Collections.sort(arr); // it will store inside arraylist and sort it automatically
			
			
			
			
			 for(String Sorted:arr) 
			 {
				 System.out.println(Sorted); 
			 }
			 
			
			/*
			 * //to print this in a reverse order for(int i=arr.size()-1; i>=0;i--) {
			 * System.out.println(arr.get(i)); }
			 */
			
			/*
			 * Collections.sort(arr,Collections.reverseOrder());
			 * 
			 * 
			 * for(String Sorted:arr) { System.out.println(Sorted); }
			 */
			 
			driver.quit();
	}

}
