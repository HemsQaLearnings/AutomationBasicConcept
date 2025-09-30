package Day3;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class browserWidth {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		Dimension d=new Dimension(1200,1700);
		
		driver.manage().window().setSize(d);
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);

		// to drag a browser
		
		Point p = new Point(500,300);
		driver.manage().window().setPosition(p);
		Thread.sleep(5000);
		driver.quit();
	}

}
