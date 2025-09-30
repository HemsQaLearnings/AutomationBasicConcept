package Day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class groupPrg {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		// FirefoxDriver driver=new FirefoxDriver();
		// EdgeDriver driver=new EdgeDriver();

		driver.manage().window().maximize();
		Thread.sleep(2000);

		driver.get(
				"file:///E:/ExcelR/SELENIUM%20NOTES%20HEMANTH-20240607T113703Z-001/SELENIUM%20NOTES%20HEMANTH/Selenium%20Trainer%20Notes/Html%20files/groupbyindex.html");
		Thread.sleep(2000);

		/*
		 * WebElement last_checkbox =
		 * driver.findElement(By.xpath("//input[@type='checkbox'][last()]"));
		 * last_checkbox.click();
		 */

		List<WebElement> even_checkboxList = driver.findElements(By.xpath("//input[@type='checkbox'][position() mod 2=1]"));//interact with odd numbers
		// even_checkbox.click();

		//List<WebElement> check_ele = driver.findElements(By.xpath("//input[@type='checkbox']"));

		for (WebElement evencheckbox : even_checkboxList) {
			Thread.sleep(2000);
			evencheckbox.click();
		}

		// driver.quit();
	}

}
