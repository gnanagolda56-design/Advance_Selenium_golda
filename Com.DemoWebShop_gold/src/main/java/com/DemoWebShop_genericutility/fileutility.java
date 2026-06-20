package com.DemoWebShop_genericutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class fileutility {
	public String readdatafrompropertyfile(String key) throws IOException
	{
		FileInputStream fis= new FileInputStream(frameworkconstants.propertyfilepath);
		Properties pro=new Properties();
		pro.load(fis);
		String value = pro.getProperty(key);
		return value;
		}
public String readdatafromexcelfile(String sheetname,int rownum,int cellnum) throws EncryptedDocumentException, IOException
{
	FileInputStream fis= new FileInputStream(frameworkconstants.excelfilepath);

	  Workbook wb = WorkbookFactory.create(fis);
	 String value = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
	 return value;
	  
	
}
}
