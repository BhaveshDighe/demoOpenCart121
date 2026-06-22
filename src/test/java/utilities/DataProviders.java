package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	//DataProvider 1
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
		String path=".\\testData\\OpenCartTestData.xlsx";//taking the XL file from testData
		
		ExcelUtility xlutil=new ExcelUtility(path);//creating an object for excellutility.java
		
		int totalrows=xlutil.getRowCount("sheet1");
		int totalcols=xlutil.getCellCount("Sheet1",1);
		
		String logindata[][]=new String[totalrows][totalcols];//created for 2dimension array which can store data from XL file
		
		for(int i=1; i<=totalrows; i++)//read the data from Xl string into i
		{
			for(int j=0; j<totalcols; j++) //i is rows and j is column
			{
				logindata[i-1][j]=xlutil.getCellData("Sheet1", i, j); //1,0
				//Array index stats from 0 thats why i-1
			}
		}
		return logindata; //returning two dimwnsion array
	}
	

	
}
