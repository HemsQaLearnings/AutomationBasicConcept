package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class location_ofElement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		
		WebElement aus = driver.findElement(By.xpath("//a[contains(text(),'Become an')]"));
		
		
		
		Point location = aus.getLocation();
		System.out.println(location);
		
		Point location2 = aus.getLocation();
		int x = location2.getX();
		
		int y = location2.getY();
		
		System.out.println("locaiton of x :  "+x);
		System.out.println("--------------------------------------------------");
		System.out.println("Location of y : "+y);
		
		//driver.quit();
	}

}
