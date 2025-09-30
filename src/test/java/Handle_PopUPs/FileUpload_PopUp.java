package Handle_PopUPs;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload_PopUp {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(8000);
		

		
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
		Thread.sleep(2000);
		
		 WebElement uploadFile = driver.findElement(By.id("fileInput"));
		 Thread.sleep(7000);
		 
		 
		 uploadFile.sendKeys("C:\\Users\\excel\\OneDrive\\Pictures\\hems.png");
	
		 
		// Runtime.getRuntime().exec("E:\\ExcelR\\SELENIUM NOTES HEMANTH-20240607T113703Z-001\\SELENIUM NOTES HEMANTH\\Selenium Trainer Notes\\AutoIt Files\\FristScript.au3");
		 //the above file will not support java so please right click on the file and click on compile script(x86) and then paste it new file
		 
		// Runtime.getRuntime().exec("E:\\ExcelR\\SELENIUM NOTES HEMANTH-20240607T113703Z-001\\SELENIUM NOTES HEMANTH\\Selenium Trainer Notes\\AutoIt Files\\SecondScript.exe");
			Thread.sleep(8000);
			
			
			driver.quit();
	}

}
