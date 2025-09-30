package Day4_JavaScript_prg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class scroll_twotimes {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		for(int i=0; i<2;i++)
		{
			js.executeScript("window.scrollBy(0,500)");
			 Thread.sleep(2000);
		}
		for(int i=0; i<2;i++)
		{
			js.executeScript("window.scrollBy(0,-500)");
			 Thread.sleep(2000);
		}
		
		 Thread.sleep(2000);
		 driver.quit();

	}

}
