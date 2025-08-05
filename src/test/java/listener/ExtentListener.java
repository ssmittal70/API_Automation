package listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListener implements ITestListener {
	
	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;

	public void configureReport() {
		
		 String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
	     htmlReporter = new ExtentSparkReporter(reportPath);
	        
		reports = new ExtentReports();
		reports.attachReporter(htmlReporter);
		
		//add system/env info to the report
		
		reports.setSystemInfo("Machine", "Test Pc1");
		reports.setSystemInfo("OS", "Windows");
		reports.setSystemInfo("browser", "chrome");
		reports.setSystemInfo("environment", "QA");
		
		//conf. to change look and feel
		
		htmlReporter.config().setDocumentTitle("RestAssured Test Report");
		htmlReporter.config().setReportName("RestAssured Test Execution Report");
		htmlReporter.config().setTheme(Theme.DARK);
				
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		
		System.out.println("started execution of test case: " + result.getName());
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		System.out.println("Name of the test case passed --->"+ result.getName());
		test = reports.createTest(result.getName());
		test.log(Status.PASS, MarkupHelper.createLabel("Name of the passed testcase  is : "+result.getName(), ExtentColor.GREEN));
		System.out.println("");
		 
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		System.out.println("Name of the test case failed --->"+ result.getName());
		test = reports.createTest(result.getName());
		test.log(Status.FAIL, MarkupHelper.createLabel("Name of the failed testcase  is : "+result.getName(), ExtentColor.RED));	
		test.fail(result.getThrowable());
		System.out.println("");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		System.out.println("Name of the test case skipped --->"+ result.getName());
		test = reports.createTest(result.getName());
		test.log(Status.SKIP, MarkupHelper.createLabel("Name of the skipped testcase  is : "+result.getName(), ExtentColor.YELLOW));		
		test.skip(result.getThrowable());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		
		System.out.println("Execution Started--->");
		configureReport();
		
		
	}

	@Override
	public void onFinish(ITestContext context) {
		
		System.out.println("Generating detailed execution report");
		reports.flush();
	}
	

	
	
	
	

}
