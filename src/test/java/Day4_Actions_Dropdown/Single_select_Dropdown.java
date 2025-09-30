package Day4_Actions_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Single_select_Dropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		//single dropdown wepage
		//driver.get("file:///C:/Users/excel/OneDrive/Documents/Hemanth%20Folders/selenium%20Hemanth%20Note%20PPT/Html%20files/Single_dropdown.html");
		
		//Multiple dropdown wepage
		driver.get("file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/Single_dropdown.html");
		Thread.sleep(2000);
		//select dropdown 
		WebElement drop_down = driver.findElement(By.xpath("//select[@id='dropdown']"));
		Thread.sleep(2000);
		
		//select belongs to dropdown so inorder to interact with dropdown you have to create an object for select class and pass the address of element
		Select sel=new Select(drop_down);
		//to verify it is a signle or multiple dropdown use a  non-static method which is available
		if(sel.isMultiple())
		{
			System.out.println("Multiple select dropdown");
		}else
		{
			System.out.println("single select dropdown");
		}
		Thread.sleep(2000);
		driver.quit();
	}

}
