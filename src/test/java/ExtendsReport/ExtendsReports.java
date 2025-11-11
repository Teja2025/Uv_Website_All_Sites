package ExtendsReport;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.testng.ITestContext;   
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import baseClasses.baseClass;

public class ExtendsReports implements ITestListener {

	public ExtentSparkReporter sparkReporter; //UI of the report
	public ExtentReports extent;  //populate common info on the report
	public ExtentTest test;  //creating test case entries in the report and update status of the test methods
    String repName;


	public void onStart(ITestContext context)
	{

	/*  SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
	    Date dt=new Date();
     	String currentdatetimestamp=df.format(dt);  */

		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timestamp + ".html";
        
		sparkReporter=new ExtentSparkReporter(".\\reports\\" + repName);
		sparkReporter.config().setDocumentTitle("Automation Report"); // Title of report
		sparkReporter.config().setReportName("Functional Testing"); // name of the report
		sparkReporter.config().setTheme(Theme.DARK);

		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);

		extent.setSystemInfo("Computer Name","Asus");	
		extent.setSystemInfo("Environment","QA");
		extent.setSystemInfo("Tester Name","Tejashwini C");
		extent.setSystemInfo("os","Windows10");
		extent.setSystemInfo("Browser name","Chrome");
		extent.setSystemInfo("Application","ultraviolette_website");
		extent.setSystemInfo("User_name",System.getProperty("user.name")); //display who is using the system.

		String os=context.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);
		 
		String browser=context.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser",browser);
		
		List<String> includedGroups=context.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty())
		{
			extent.setSystemInfo("Groups",includedGroups.toString());
		}
		
		
	}

	public void onTestSuccess(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());      // create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());  // to display groups in report
		test.log(Status.PASS,result.getName()+" got successfully executed"); // update status p/f/s
	}

	public void onTestFailure(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());      // create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());  // to display groups in report
		test.log(Status.FAIL,result.getName()+ "got failed"); // update status p/f/s		
		test.log(Status.INFO,result.getThrowable().getMessage()); //return error message

		try {
			String imgPath=new baseClass().captureScreenshot(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		catch (IOException e1) {
			e1.printStackTrace();
		}	
	}

	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());      // create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());  // to display groups in report
		test.log(Status.SKIP,result.getName()+" got skipped");
		test.log(Status.INFO,result.getThrowable().getMessage());
	}

	public void onFinish(ITestContext context)
	{
		extent.flush();	
		
		// code for Automatically open the report
		
		String pathOfExtentReport=System.getProperty("user.dir")+"\\reports\\"+repName;
		File extentReport=new File( pathOfExtentReport);
		try
		{
			Desktop.getDesktop().browse(extentReport.toURI());	
		} catch (IOException e)
		{
			e.printStackTrace();
		}
	}

}
