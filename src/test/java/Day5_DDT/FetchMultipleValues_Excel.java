package Day5_DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchMultipleValues_Excel {

	public static void main(String[] args)throws EncryptedDocumentException, IOException, InterruptedException {
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Book1.xlsx");

		Workbook book = WorkbookFactory.create(fis);
		Thread.sleep(2000);
		Sheet sheet = book.getSheet("Sheet3");
		
		int p_num = sheet.getPhysicalNumberOfRows();//LastlengthNumber
		System.out.println(p_num);
		int lastRowNum = sheet.getLastRowNum(); //lastIndexNumber
		System.out.println(lastRowNum);
		
		for(int i=1; i<p_num; i++)
		{
			String printRows = sheet.getRow(i).getCell(0).toString();
			System.out.println(printRows);
		}
		
	}

}
