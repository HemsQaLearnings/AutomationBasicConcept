package Day4_TakescreenShot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Element_Screenshot_prg2 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		WebElement login_btn = driver.findElement(By.name("login"));
		Thread.sleep(2000);
		
	//	TakesScreenshot ts=(TakesScreenshot)driver;
		
		//webElement
		File temp_memory = login_btn.getScreenshotAs(OutputType.FILE);
		
		Thread.sleep(2000);
	
		//At last specify file name with extension like png or jpeg to save the screenshot inside the folder
		File permanent_folder=new File("C:\\ExcelR\\SELENIUM NOTES HEMANTH-20240607T113703Z-001\\SELENIUM NOTES HEMANTH\\Selenium Trainer Notes\\Html files\\ScreenShot\\ts_screenshot.png");
		Thread.sleep(3000);
		FileHandler.copy(temp_memory, permanent_folder);
		Thread.sleep(2000);
		driver.quit();
		

	}

}
