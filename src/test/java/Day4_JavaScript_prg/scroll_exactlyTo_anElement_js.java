package Day4_JavaScript_prg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scroll_exactlyTo_anElement_js {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);

		WebElement scrolltoele = driver.findElement(By.xpath("//a[contains(text(),'Become an Affiliate')]"));

		// first method

//		Point location = scrolltoele.getLocation();
//		Thread.sleep(1000);
//		int x = location.getX();
//		int y = location.getY();
//
//		System.out.println(x);
//		System.out.println(y);
//
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		js.executeScript("window.scrollBy( "+x+" , "+y+ ")");
//		Thread.sleep(5000);
//		scrolltoele.click();
//		Thread.sleep(2000);

		// second method

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", scrolltoele);
		scrolltoele.click();
		Thread.sleep(2000);

		driver.quit();
	}

}
