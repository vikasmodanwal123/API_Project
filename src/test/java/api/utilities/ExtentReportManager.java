package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;



public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	String repName;
	
	public void onStart(ITestContext context)
	{
		String timestamp= new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repName="TestReport-" + timestamp + ".html";
		sparkReporter=new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/" + repName);
		sparkReporter.config().setDocumentTitle("Automation Report");
		sparkReporter.config().setReportName("Functional Testing");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Application Name", "OrangeHRM");
		extent.setSystemInfo("Environement", "QA");
		extent.setSystemInfo("Tester Name", System.getProperty("user.name"));
			
	}
	
	public void onTestSuccess (ITestResult result)
	{
		test=extent.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		test.log(Status.PASS, "Test Cases passed is :" +result.getName());
		
	}
	
	public void onTestFailure(ITestResult result) {
	    test = extent.createTest(result.getName());
	    test.createNode(result.getName());
	    test.assignCategory(result.getMethod().getGroups());
	    test.log(Status.FAIL, "Test case failed: " + result.getName());
	    test.log(Status.FAIL, "Failure reason: " + result.getThrowable().getMessage());
	}

	
	public void OnTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getName());
		test.log(Status.SKIP, "Test cases skipped:" +result.getName());
		
	}
	
	public void onFinish(ITestContext context)
	{
		extent.flush();
	}
	

}
