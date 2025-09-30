package Day5_DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Twodimension_DataFetching {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\multipledata_loginPage.xlsx");

		Workbook book = WorkbookFactory.create(fis);
		Thread.sleep(2000);
		Sheet sheet = book.getSheet("sheet1");
		
		int lastRow = sheet.getPhysicalNumberOfRows();
		int lastColumn = sheet.getRow(0).getPhysicalNumberOfCells();
		
		Object[][]data=new Object[lastRow] [lastColumn];
		
		for(int i=0; i<lastRow;i++)
		{
			for(int c=0; c<lastColumn; c++)
			{
				String Value = sheet.getRow(i).getCell(c).toString();
				System.out.print(Value+" =========");
				
			}
			System.out.println("================");
		}
		
	}

}
