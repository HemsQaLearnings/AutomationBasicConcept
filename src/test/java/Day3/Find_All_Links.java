package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class Find_All_Links {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);

		// Find all links on the page
		List<WebElement> allLinks = driver.findElements(By.xpath("//a"));

		int count = allLinks.size();
		Thread.sleep(3000);
		System.out.println("Total no of LInks is : "+count);

		//Find all the images on amazon webpage
		List<WebElement> allimages = driver.findElements(By.tagName("img"));
		
		int img_count = allimages.size();
		System.out.println("Total no of image present is : "+img_count);
		Thread.sleep(3000);
		//driver.quit();
	}

}
