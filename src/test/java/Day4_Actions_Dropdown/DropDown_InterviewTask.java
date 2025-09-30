package Day4_Actions_Dropdown;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown_InterviewTask {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		// Multiple dropdown wepage
		driver.get(
"file:///C:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/Single_and_Multiple_dropdown.html");
		Thread.sleep(2000);
        
        // Locate dropdown elements
        WebElement dropdown1 = driver.findElement(By.id("dropdown1"));
        WebElement dropdown2 = driver.findElement(By.id("dropdown2"));
        
        // Create Select objects for both dropdowns
        Select select1 = new Select(dropdown1);
        Select select2 = new Select(dropdown2);
        
        // Get all options from the dropdowns
        List<WebElement> options1 = select1.getOptions();
        List<WebElement> options2 = select2.getOptions();
        
        // Using sets to store unique and duplicate elements
        Set<String> uniqueElements = new HashSet<>();
        
        Set<String> duplicateElements = new HashSet<>();
        
        // Finding duplicate elements
        for (WebElement option1 : options1) 
        {
            String text1 = option1.getText();
            for (WebElement option2 : options2)
            {
                String text2 = option2.getText();
                if (text1.equalsIgnoreCase(text2)) 
                {
                    duplicateElements.add(text1);
                }
            }
        }
        
        // Output duplicate elements
        System.out.println("Duplicate elements are:");
        System.out.println(" ");
        for (String duplicate : duplicateElements) {
            System.out.println(duplicate);
            System.out.println("----------------------------------------");
            Thread.sleep(2000);
        }
        
        // Finding unique elements in dropdown1
        for (WebElement option1 : options1) {
            String text1 = option1.getText();
            boolean isUnique = true;
            for (WebElement option2 : options2) 
            {
                String text2 = option2.getText();
                if (text1.equalsIgnoreCase(text2)) 
                {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                uniqueElements.add(text1);
            }
        }
        
        // Output unique elements
        System.out.println("Unique elements in dropdown1 are:");   
        System.out.println(" ");
        for (String unique : uniqueElements) {
            System.out.println(unique);
            System.out.println("----------------------------------------");
            Thread.sleep(2000);
        }
        
        // Close the browser
        driver.quit();


	}

}
