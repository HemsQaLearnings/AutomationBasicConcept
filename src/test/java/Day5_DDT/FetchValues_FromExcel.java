package Day5_DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchValues_FromExcel {


	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		//Specifiy the address of Excel File
		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\Book1.xlsx");
		
		// in order get the complete control on excel file
		Workbook book=WorkbookFactory.create(fis);
		
		//inside the book specify which sheet
		Sheet sheet = book.getSheet("Sheet1");
			
		//specify the row index value
		Row row = sheet.getRow(5);
		
		//specify the column index value
		Cell cell = row.getCell(5);
		
		//to fetch the string data cell value 
		
	//	String cellValue = cell.getStringCellValue();
	//	System.out.println(cellValue);
		
		//to fetch the Numberic  data cell value 
		
	//	double numericCellValue = cell.getNumericCellValue();
	//	System.out.println(numericCellValue);
		
		//to fetch the all data cell value 
		String stringCellValue = cell.toString();
		System.out.println(stringCellValue);
		
		fis.close();
	}

}
