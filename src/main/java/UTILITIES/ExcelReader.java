package UTILITIES;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



import model.transaction;
import model.user;

public class ExcelReader {
	

	    public static List<transaction> readTransactions(String fileName) throws Exception {

	        List<transaction> list = new ArrayList<>();

	        InputStream is = ExcelReader.class
	                .getClassLoader()
	                .getResourceAsStream(fileName);

	        Workbook workbook = WorkbookFactory.create(is);
	        Sheet sheet = workbook.getSheetAt(0);

	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Row row = sheet.getRow(i);

	            list.add(new transaction(
	                    row.getCell(0).getStringCellValue(),
	                    row.getCell(1).getNumericCellValue(),
	                    row.getCell(2).getStringCellValue()
	            ));
	        }

	        workbook.close();
	        return list;
	    }

	    public static List<user> readUsers(String fileName) throws Exception {

	        List<user> list = new ArrayList<>();

	        InputStream is = ExcelReader.class
	                .getClassLoader()
	                .getResourceAsStream(fileName);

	        Workbook workbook = WorkbookFactory.create(is);
	        Sheet sheet = workbook.getSheetAt(0);

	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Row row = sheet.getRow(i);

	            list.add(new user(
	                    row.getCell(0).getStringCellValue(),
	                    row.getCell(1).getStringCellValue()
	            ));
	        }

	        workbook.close();
	        return list;
	    }
	}


