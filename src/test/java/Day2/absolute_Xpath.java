package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class absolute_Xpath {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		//FirefoxDriver driver=new FirefoxDriver();
		//EdgeDriver driver=new EdgeDriver();
		
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("file:///C:/Users/excel/OneDrive/Documents/Hemanth%20Folders/selenium%20Hemanth%20Note%20PPT/absolutexpath.html");
		Thread.sleep(2000);

		// to find A
		String text = driver.findElement(By.xpath("html/body/div[2]/input[2]")).getText();
		System.out.println("the text name is :"+text);
		
		driver.quit();
	}

}
