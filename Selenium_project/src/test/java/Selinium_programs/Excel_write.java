package Selinium_programs;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.File;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_write {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String filePath = "/Users/athirapa144gmail.com/Desktop/Write_excel.xlsx.numbers" ;// excelpath
XSSFWorkbook workbook = new XSSFWorkbook();
XSSFSheet sheet = workbook.createSheet("Sheet1");
String[][] data = {
		{"Username","Password","Message"},
		{"User","pass","hi"},
		{"User","pass","user"	},
		{"User","pass","user"}
		

};

for (int i=0; i<data.length;i++) {
	XSSFRow row = sheet.createRow(i);
	for (int j =0;j<data[i].length;j++) {
		XSSFCell cell = row.createCell(j);
		cell.setCellValue(data[i][j]);
		
	}}
try (FileOutputStream fileout = new FileOutputStream(new File(filePath))){
	workbook.write(fileout);
	
	System.out.println("Excel file written sucessfully:"+ filePath);
}
catch (IOException e) {
	e.printStackTrace();
	
	
	}
try { workbook.close();
}
catch (IOException e ) {
	e.printStackTrace();
	
		
	
}
	}

}
