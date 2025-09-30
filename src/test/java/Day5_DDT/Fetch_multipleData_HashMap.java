package Day5_DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Fetch_multipleData_HashMap {

	public static void main(String[] args)throws EncryptedDocumentException, IOException, InterruptedException 
	{
		FileInputStream fis = new FileInputStream(".\\src\\\\test\\resources\\Book1.xlsx");
		
		Workbook book = WorkbookFactory.create(fis);
		Thread.sleep(2000);
		
		Sheet sheet = book.getSheet("sheet3");
		
			int lastRowNum = sheet.getLastRowNum();
			System.out.println(lastRowNum);//lastIndexNumber
			System.out.println("===========================");
			
			
		HashMap<String,String>hmap=new HashMap<String,String>();
		
		for(int i=1; i<lastRowNum; i++)
		{
			String key = sheet.getRow(i).getCell(0).toString();
			String value = sheet.getRow(i).getCell(1).toString();
			
			hmap.put(key, value);
			
			System.out.println(key+"\t"+value);
		}
		
		/*
		 * for(Map.Entry<String, String> ld:hmap.entrySet()) { String key = ld.getKey();
		 * String value = ld.getValue(); System.out.println(key+" "+value); }
		 */
	}

}
