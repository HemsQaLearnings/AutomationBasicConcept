package Day5_DDT;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WriteMultipleDataInto_Excel {

	public static void main(String[] args)throws EncryptedDocumentException, IOException, InterruptedException {
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Write_Multiple_Data.xlsx");

		Workbook book = WorkbookFactory.create(fis);
		Thread.sleep(2000);
		Sheet sheet = book.getSheet("sheet1");
		
		//create data in 2dimension array
		Object[] [] data= {
				{"Name","Age","city","Boolean Value"},
				{"Hemanth","30","Bangalore",true},
				{"Amrutha","27","Somvarpet",true},
		};
		//write data to the sheet
		int rowNum=0;
		for (Object[] rowData:data) 
		{
			
			Row rowdata = sheet.createRow(rowNum++);
			int cellNum=0;
			for(Object ColData:rowData) {
				
				Cell createdCell = rowdata.createCell(cellNum++);
				
				if(ColData instanceof String)
				{
					createdCell.setCellValue((String)ColData);
				}else if(ColData instanceof Integer)
				{
					createdCell.setCellValue((Integer)ColData);
				}
				else if(ColData instanceof Boolean)
				{
					createdCell.setCellValue((Boolean)ColData);
				}
			}
			
		}
		FileOutputStream fout= new FileOutputStream(".\\src\\test\\resources\\Write_Multiple_Data.xlsx");
		book.write(fout);
		System.out.println("Multiple data is updated===> please go and check");
	}

}
