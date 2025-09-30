package Day4_Actions_Dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown_task2 {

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

		if (sel.isMultiple()) 
		{
			
			//to find the no of options in dropdown
			List<WebElement> options = sel.getOptions();
			int count_options = options.size();
			System.out.println("No of options present is :"+count_options); //4
			Thread.sleep(2000);
			//to fecth the options text
			for(WebElement all_opt:options)
			{
					String fetch_alltext = all_opt.getText();
				System.out.println(fetch_alltext);
			}
			System.out.println("Multiple select dropdown");
			
			sel.selectByIndex(0); // Trisha
			Thread.sleep(2000);
			sel.selectByValue("B"); //Anushka
			Thread.sleep(2000);
			sel.selectByValue("C"); //Nayanathara 
			Thread.sleep(2000);
			sel.selectByVisibleText("Rashmika"); //Rashmika
			Thread.sleep(2000);
			
			//deselect option
			sel.deselectByIndex(3); //Rashmika
			Thread.sleep(2000);
			List<WebElement> allSelectedOptions = sel.getAllSelectedOptions();
			
			for(WebElement dbox:allSelectedOptions)
			{
				String text1 = dbox.getText();
				if(text1.equalsIgnoreCase("Anushka")) {
					System.out.println(text1+" She is present & now i will deleselect her next");
					sel.deselectByVisibleText("Anushka");
				}
				else if(text1.equalsIgnoreCase("Nayanathara")) {
					System.out.println(text1+" She is present ");
				
				}
			}
			WebElement firstSelectedOption = sel.getFirstSelectedOption();
			String text3 = firstSelectedOption.getText();
			System.out.println("This is the first selected option ===> "+text3);
			
		} else {
			System.out.println("single select dropdown");
			sel.selectByIndex(2); //Nayanathara
		}
		Thread.sleep(2000);
		driver.quit();

	}

}
