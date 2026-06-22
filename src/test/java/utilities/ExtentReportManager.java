package utilities;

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

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener{
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	String repName;
	
	public void onStart(ITestContext testContext) {
	/*SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
	Date dt=new Date();
	String currentdatetimestamp=df.format(dt);
	*/
		//----or----- instead of three line this one line
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());//SimpleDateFormat is predefined class, date format to geerate the file in which format
	//time stamp
	
		repName = "Test-Report-" + timeStamp + ".html";
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); // specify locaction of report to generate
	
		sparkReporter.config().setDocumentTitle("opencart Automation Report"); // Title of the report
		sparkReporter.config().setReportName("opencart Functional Testing"); // name of the report
		sparkReporter.config().setTheme (Theme.DARK); //theme of the report
	
	//Data to display on report
		extent=new ExtentReports();
		extent.attachReporter (sparkReporter);
		extent.setSystemInfo("Application", "opencart");//hardcoded
		extent.setSystemInfo("Module", "Admin");//hardcoded
		extent.setSystemInfo("Sub Module", "Customers");//hardcoded
		extent.setSystemInfo("User Name", System.getProperty("user.name"));//system owner name is displayed	
		extent.setSystemInfo("Environemnt", "QA");//hardcoded
	
		String os= testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);//getting OS name from the XML file dynamically
	
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser); //getting browser name from the XML file dynamically
	
		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
	//storing the groups into includedGroups variable & Display the grous that included in the XML file in  the extent report
		if(!includedGroups.isEmpty()) {
		//checking the includedGroups groups should not empty in XML
		
			extent.setSystemInfo("Groups", includedGroups.toString());
	//this will add the all groups in report
		}	
	}
	
	public void onTestSuccess (ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());//creates the entry in extent reports Getting the class name which is executed 
		test.assignCategory(result.getMethod().getGroups()); // to display groups in report
		test.log(Status.PASS, result.getName()+" got successfully executed");//getting the logs of test 
		}
	
		public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, result.getName()+" got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		try {
			String imgPath = new BaseClass().captureScreen (result.getName());
			test.addScreenCaptureFromPath(imgPath);
			
			} catch (IOException e1) 
			{
			e1.printStackTrace();			
			}
		}
	public void onTestSkipped (ITestResult result) {
		test = extent.createTest (result.getTestClass().getName());
		test.assignCategory (result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName()+" got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
			}
		
	public void onFinish (ITestContext testContext) {
		extent.flush();
		
		String pathofExtentReport = System.getProperty("user.dir")+"\\reports\\"+repName;
		File extentReport = new File(pathofExtentReport);
		
		try {
		Desktop.getDesktop().browse (extentReport.toURI());
		} 
		catch (IOException e) 
		{
		
		e.printStackTrace();
		}
	}
	
	
}
