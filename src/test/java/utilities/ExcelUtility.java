package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle style;
	String path;
	
	public ExcelUtility (String path)
	{
		this.path=path;
	}
	
	public int getRowCount (String sheetName) throws IOException
	{
		fi=new FileInputStream (path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet (sheetName);
		int rowcount=sheet.getLastRowNum();
		workbook.close();
		fi.close();
		return rowcount;
	}
	
	public int getCellCount(String sheetName, int rownum) throws IOException
	{
		fi=new FileInputStream(path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
		row=sheet.getRow(rownum);
		int cellcount=row.getLastCellNum();
		workbook.close();
		fi.close();
		return cellcount;
	}
	
	public String getCellData (String sheetName, int rownum, int colnum) throws IOException
	{
		fi=new FileInputStream(path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
		row=sheet.getRow(rownum);
		cell=row.getCell(colnum);
	
		DataFormatter formatter = new DataFormatter(); //this will converts any data type into string 
	
		String data; //it is a empty variable and later it will store the converted string value
		try{
				data=formatter.formatCellValue(cell); //this line will coverrt any number bollean data into string
			}
		catch (Exception e) //if something goes wrong in try java jumps here 
			{
				data="";//if an error/exception occurs store an empty string
			}
		workbook.close(); //close workbook
		fi.close();//close file
		return data;//now return the data that stored in data variable
		}
	
	public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException
	{
	File xlfile=new File(path);
	if(!xlfile.exists())
	// If file not exists then create new file
		{
		workbook=new XSSFWorkbook(); //this is the create block
		fo=new FileOutputStream(path);
		workbook.write(fo);
		}
	
		fi=new FileInputStream(path);
		workbook=new XSSFWorkbook(fi);
		
		if(workbook.getSheetIndex(sheetName)==-1) // If sheet not exists then create new Sheet
			workbook.createSheet (sheetName);
		sheet=workbook.getSheet(sheetName);
		
		if (sheet.getRow(rownum)==null)
		// If row not exists then create new Row
			sheet.createRow(rownum);
		row=sheet.getRow(rownum);
		
		cell=row.createCell(colnum);
		cell.setCellValue(data);
		fo=new FileOutputStream(path);
		workbook.write(fo);
		workbook.close();
		fi.close();
		fo.close();		
	}
	
	public void fillGreenColor (String sheetName, int rownum, int colnum) throws IOException
	{
		fi=new FileInputStream (path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
	
		row=sheet.getRow(rownum);
		cell=row.getCell(colnum);
	
		style=workbook.createCellStyle();
	
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern (FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		workbook.write(fo);
		workbook.close();
		fi.close();
		fo.close();
	
	}
	
	public void fillRedColor(String sheetName, int rownum, int colnum) throws IOException {
		fi=new FileInputStream (path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
		row=sheet.getRow(rownum);
		cell=row.getCell(colnum);
		style=workbook.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		workbook.write(fo);
		workbook.close();
		fi.close();
		fo.close();
		}
}
