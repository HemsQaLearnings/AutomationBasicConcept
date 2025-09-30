package Handle_PopUPs;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class parent_browser {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demoqa.com/browser-windows");
		Thread.sleep(8000);

		driver.findElement(By.id("windowButton")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("messageWindowButton")).click();
		Thread.sleep(3000);

		String Parent_id = driver.getWindowHandle();
		System.out.println("This is a Parent id : " + Parent_id);
		Thread.sleep(2000);

		Set<String> all_id = driver.getWindowHandles();
		Thread.sleep(2000);

		// Since,we have Multiple elements, We have to fetch 1 by 1 so we go for
		// foreach-Loop

		for (String id : all_id) {

			System.out.println(id);
			System.out.println("----------------------------------");
			Thread.sleep(1000);
		}

		driver.quit();

	}

}
