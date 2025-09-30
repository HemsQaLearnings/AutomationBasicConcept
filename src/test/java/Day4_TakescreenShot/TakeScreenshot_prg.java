package Day4_TakescreenShot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakeScreenshot_prg {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		Thread.sleep(2000);
		File temp_memory = ts.getScreenshotAs(OutputType.FILE);
		Thread.sleep(2000);
		//At last specify file name with extension like png or jpeg to save the screenshot inside the folder
		File permanent_folder=new File("E:\\ExcelR\\SELENIUM NOTES HEMANTH-20240607T113703Z-001\\SELENIUM NOTES HEMANTH\\Selenium Trainer Notes\\Screenshot_Folder\\ts_login_btn_defect.jpeg");
		Thread.sleep(2000);
		FileHandler.copy(temp_memory, permanent_folder);
		Thread.sleep(2000);
		driver.quit();
		

	}

}
