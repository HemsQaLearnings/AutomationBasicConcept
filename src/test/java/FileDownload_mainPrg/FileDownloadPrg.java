package FileDownload_mainPrg;

import java.io.File;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileDownloadPrg {

	//downloaded file location
	private static String Fpath = "C:\\Users\\excel\\Downloads\\";
	//downloaded file Name
	private static String fname = "sample3.pdf";
	
	private static String desired_FpathLocation="C:\\ChromeDownloads\\";
	
	private static boolean isFileExist(String path)
	{
		File f=new File(path);
		
		if(f.exists())
		{
			return true;
		}else {
			return false;
		}
			
	}
	public static void main(String[] args) throws InterruptedException {
		
		
		HashMap hm=new HashMap();
		
		hm.put("download.default_directory",desired_FpathLocation);
		
		//to set this we use ChromeOptions class
		ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("prefs", hm); //prefs is just a string name where we would like to save 
		
		WebDriver driver = new ChromeDriver(options);

		driver.manage().window().maximize();

		driver.get("https://filesamples.com/formats/pdf");
		Thread.sleep(2000);
		

		  JavascriptExecutor js=(JavascriptExecutor)driver;
		  
		//before we download lets check weather the same file exist already
		 // System.out.println("Before downloaded the path : "+ isFileExist(Fpath+fname));
		  
		//  step2 modify to check whether file exist in desired location or not
		  System.out.println("Before downloaded the path : "+ isFileExist(desired_FpathLocation+fname));
		  //scroll to download sample.pdf button
		  WebElement download_button= driver.findElement(By.xpath("(//div[@class='output']//ancestor::a)[1]"));
		  js.executeScript("arguments[0].click();", download_button);
		  Thread.sleep(2000);
		
		  //lets verify whether the file exist or not
		//  System.out.println("After downloaded the path :"+isFileExist(Fpath+fname));
		  
		//  step2 modify to check whether file exist in desired location or not
				  System.out.println("After downloaded the path : "+ isFileExist(desired_FpathLocation+fname));
				  
				  Thread.sleep(3000);
		  driver.quit();
	}

}
