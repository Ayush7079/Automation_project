package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Resusebal {

	public static String getproperty(String Key)  {
////		create a java representation object for External file
//		FileInputStream fis  =	new FileInputStream("./src/main/resources/commonData.properties");
//		
////		create an object of a properties class
//		Properties prop = new Properties();
//		
////		load the file from fis object to properties object
//		
//		prop.load(fis);
//
////		fetch the data from properties file
//		return prop.getProperty(Key);

		FileInputStream fis = null;
		try {
			 fis  =	new FileInputStream("./src/main/resources/commonData.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		Properties prop = new Properties();
		
		try {
			prop.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		return prop.getProperty(Key);
		
	}
	
	
	public static String getSingleDataFromExcel(String sheetname,int rowNum,int cellNum) {
		FileInputStream fis=null;
		try {
			fis=new FileInputStream("./src/test/resources/test_Script_Data.xlsx");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
		System.out.println(e.getMessage());
		}
		Workbook book=null;
		try {
			book = WorkbookFactory.create(fis);
	
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		
	
		Sheet sheet = book.getSheet(sheetname);
		
		Row row = sheet.getRow(rowNum);
		
		Cell cell = row.getCell(cellNum);
			return cell.toString();
		
	}
	
	
	public static String[][] getMultipleDataFromExcel(String SheetName) {
		
		FileInputStream fis = null;
		Workbook book=null;
		try {
		fis = new FileInputStream("./src/test/resources/multi_data_ts.xlsx");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		
		
		try {
			book = WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			
		} 
		
		Sheet sheet = book.getSheet(SheetName);
		
	    int rows = sheet.getPhysicalNumberOfRows();
		int cells = sheet.getRow(0).getPhysicalNumberOfCells();
		
		String [][]data = new String[rows-1][cells];
		for (int i = 1; i < rows; i++) {
			for (int j = 0; j < cells; j++) {
				data[i-1][j]=sheet.getRow(i).getCell(j).toString();
			}
		}
	    return data;
	}
	
}
