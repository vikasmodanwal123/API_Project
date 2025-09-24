package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders
{
	@DataProvider(name="userdata")
	public String[][] getData() throws IOException
	{
		String path=".\\testData\\API_Test_Data.xlsx";
		ExcelUtility xlutil=new ExcelUtility(path);
		
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalcols=xlutil.getCellCount("Sheet1",1);
		String apidata[][]=new String [totalrows][totalcols];
		for(int i=1; i<=totalrows; i++)
		{
			for (int j=0;j<totalcols; j++)
			{
				apidata[i-1][j]=xlutil.getCellData("Sheet1", i, j);
			}
		}
		return apidata;
		
	}
	
	@DataProvider(name="createuser")
	public String [][] getUserData() throws IOException
	{
		String path=".\\testData\\Test_New_Data.xlsx";
		ExcelUtility xlutil=new ExcelUtility(path);
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalcols=xlutil.getCellCount("Sheet1",1);
		String createuserdata[][]=new String [totalrows][totalcols];
		for(int i=1; i<=totalrows; i++)
		{
			for (int j=0;j<totalcols; j++)
			{
				createuserdata[i-1][j]=xlutil.getCellData("Sheet1", i, j);
			}
		}
		return createuserdata;
	} 
	@DataProvider(name="createjob")
	public String [][] getjobData() throws IOException
	{
		String path=".\\testData\\Role_Creation_data.xlsx";
		ExcelUtility xlutil=new ExcelUtility(path);
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalcols=xlutil.getCellCount("Sheet1",1);
		String createjobdata[][]=new String [totalrows][totalcols];
		for(int i=1; i<=totalrows; i++)
		{
			for (int j=0;j<totalcols; j++)
			{
				createjobdata[i-1][j]=xlutil.getCellData("Sheet1", i, j);
			}
		}
		return createjobdata;
	}
	
	@DataProvider(name="usernames")
	public String[] getUsersName()throws IOException
	{
		String path=".\\testData\\API_Test_Data.xlsx";
        ExcelUtility xlutil=new ExcelUtility(path);
		
		int totalrows=xlutil.getRowCount("Sheet1");
		
		String unames[]=new String [totalrows];
		for(int i=1; i<=totalrows; i++)
		{
			unames[i-1]=xlutil.getCellData("Sheet1",i, 1);
		}
		return unames;
	}
	
	@DataProvider(name="storeData")
	public String[][] getstoreData() throws IOException
	{
		String path=".\\testData\\Store_Test_Data.xlsx";
		ExcelUtility xlutil=new ExcelUtility(path);
		
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalcols=xlutil.getCellCount("Sheet1",1);
		String storeapidata[][]=new String [totalrows][totalcols];
		for(int i=1; i<=totalrows; i++)
		{
			for (int j=0;j<totalcols; j++)
			{
				storeapidata[i-1][j]=xlutil.getCellData("Sheet1", i, j);
			}
		}
		return storeapidata;
		
	}

}
