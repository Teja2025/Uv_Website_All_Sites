package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class dataProviders {

	//DataProviders 1

	@DataProvider(name = "SigninData")
	public String[][] getSigninData() throws IOException {
	
	    String path = "C:\\Users\\Tejashwini C\\eclipse-workspace\\Automation_Framework\\TestData\\newtesting_data.xlsx";
	    excelUtility xlutil = new excelUtility(path);

	    int totalRows = xlutil.getRowCount("Sheet1");
	    int totalCols = xlutil.getCellCount("Sheet1", 1);

	    String[][] logindata = new String[totalRows][totalCols];

	    for (int i = 1; i <= totalRows; i++) {
	        for (int j = 0; j < totalCols; j++) {
	            logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j);
	            System.out.println("Reading data: " + logindata[i - 1][j]);  // Print each email
	        }
	    }
	    return logindata;	
	}
	    
	    @DataProvider(name = "TestRideData")
		public String[][] getTestRideData() throws IOException {   
		
		    String path = "C:\\Users\\Tejashwini C\\eclipse-workspace\\Aplication\\testdata\\TestRideData.xlsx";
		    excelUtility xlutil = new excelUtility(path);

		    int totalRows = xlutil.getRowCount("Sheet1");
		    int totalCols = xlutil.getCellCount("Sheet1", 1);

		    String[][] logindata = new String[totalRows][totalCols];

		    for (int i = 1; i <= totalRows; i++) {
		        for (int j = 0; j < totalCols; j++) {
		            logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j);
		            System.out.println("Reading data: " + logindata[i - 1][j]);  // Print each data
		        }
		    }
		    return logindata;	
	    }
	    
	    @DataProvider(name = "EnquiryData")
		public String[][] getEnquiryData() throws IOException {   
		
		    String path = "C:\\Users\\Tejashwini C\\eclipse-workspace\\Aplication\\testdata\\Enquiry_Data.xlsx";
		    excelUtility xlutil = new excelUtility(path);

		    int totalRows = xlutil.getRowCount("Sheet1");
		    int totalCols = xlutil.getCellCount("Sheet1", 1);

		    String[][] logindata = new String[totalRows][totalCols];

		    for (int i = 1; i <= totalRows; i++) {
		        for (int j = 0; j < totalCols; j++) {
		            logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j);
		            System.out.println("Reading data: " + logindata[i - 1][j]);  // Print each data
		        }
		    }
		    return logindata;
	    
}
}




