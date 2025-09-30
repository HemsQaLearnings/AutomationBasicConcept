package Day2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethod {

	public static void main(String[] args) throws Throwable {
		// Opening browser
		WebDriver driver = new ChromeDriver();

		Thread.sleep(2000);
		// Opening window tab in maximize mode
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//get the url
		//driver.get("https://www.orangehrm.com/");
	
		driver.navigate().to("https://www.orangehrm.com/");
		Thread.sleep(2000);
		//refresh
		driver.navigate().refresh();
		Thread.sleep(2000);
		//open new tab
		driver.navigate().to("https://www.Facebook.com/login");
		Thread.sleep(2000);
		//navigate back
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().to("https://www.Myntra.com/");
		Thread.sleep(2000);
		//navigate forward
	//	driver.navigate().forward();
		Thread.sleep(4000);

		
		driver.quit();

	}
}
