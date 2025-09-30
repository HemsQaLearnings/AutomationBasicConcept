package Day3;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class forEachLoop_Task1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get(
				"file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/groupbyindex.html");
		Thread.sleep(2000);

		List<WebElement> list_checkboxes = driver.findElements(By.xpath("(//input[@type='checkbox'])[position() mod 2=1]"));
		Thread.sleep(2000);
		/*
		 * // to find how many checkboxes int count = list_checkboxes.size();
		 * System.out.println(count);
		 */

		/*
		 * for (int i = 0; i <count; i++) {
		 * 
		 * if(i%2==0) { WebElement cboxes = list_checkboxes.get(i); cboxes.click(); }
		 * 
		 * }
		 */

		// foreach loop
		for (WebElement list : list_checkboxes) {
			list.click();
			Thread.sleep(2000);
			
		}

		// to click on reverse method
		/*
		 * for (int i = count-1; i >= 0; i--) { WebElement cboxes =
		 * list_checkboxes.get(i); cboxes.click(); Thread.sleep(1000); }
		 */

		// to click on only even checkboxes
		/*
		 * for (int i = count-1; i >= 0; i--) { if (i % 2 == 0) { WebElement cboxes =
		 * list_checkboxes.get(i); cboxes.click(); Thread.sleep(1000); } }
		 */

		// to click on only odd number checkboxes
		/*
		 * for(int i=count-1; i>=0; i--) { if(i%2==1) { WebElement cboxes =
		 * list_checkboxes.get(i); cboxes.click(); Thread.sleep(1000); } }
		 */
		driver.quit();
	}

}
