package Day5_DDT;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WriteMultipleDataintoExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException
	{
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\AmazonLinks.xlsx");

		Workbook book = WorkbookFactory.create(fis);
		Thread.sleep(2000);
		Sheet sheet = book.getSheet("sheet1");

		WebDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(2000);
		
	List<WebElement> all_links = driver.findElements(By.xpath("//a"));
	
		
		for (int i = 0; i <all_links.size(); i++) 
		{
			String url = all_links.get(i).getAttribute("href");
			sheet.createRow(i).createCell(0).setCellValue(url);
		}
		Thread.sleep(2000);
		FileOutputStream fout= new FileOutputStream(".\\src\\test\\resources\\AmazonLinks.xlsx");
		book.write(fout);
		System.out.println("All the links which are presetn in amazon.in application is fetched please go and check");
		
		driver.quit();
	}

	

}
