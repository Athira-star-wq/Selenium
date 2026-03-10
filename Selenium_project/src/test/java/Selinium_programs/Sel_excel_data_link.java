package Selinium_programs;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Sel_excel_data_link {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
FileInputStream file = new FileInputStream(new String("/Users/athirapa144gmail.com/Desktop/readdata.xlsx"));// excel source
XSSFWorkbook workbook = new XSSFWorkbook(file);
XSSFSheet sheet = workbook.getSheetAt(0);
for (int i =1; i<=sheet.getLastRowNum();i++) {
	String username = sheet.getRow(i).getCell(0).getStringCellValue();
	String password = sheet.getRow(i).getCell(1).getStringCellValue();
	String message = sheet.getRow(i).getCell(2).getStringCellValue();
	
	System.out.println("User name : "+ username);
	System.out.println("Password: "+ password);
	System.out.println("Message: "+ message);
	
}
workbook.close();
file.close();

	}

}
