package Day5_DDT;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Write_A_Data {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		
		FileInputStream fis= new FileInputStream(".\\src\\test\\resources\\Book1.xlsx");

		Workbook book = WorkbookFactory.create(fis);
		
		Sheet sheet = book.getSheet("Sheet2");
		
		Row row = sheet.createRow(4);
		
		Cell cell = row.createCell(3);
		
		cell.setCellValue("Hemanth");
		
		FileOutputStream fout= new FileOutputStream(".\\src\\test\\resources\\Book1.xlsx");
		book.write(fout);
		System.out.println("data written sucessfully please go and check");
		
	}

}
