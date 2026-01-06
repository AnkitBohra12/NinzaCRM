package ListenersImp;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ImplementationOfListeners implements ITestListener, ISuiteListener {
	
	ExtentReports report;
	ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		ExtentSparkReporter esp = new ExtentSparkReporter("C:\\Users\\Ankit\\Documents\\My WorkSpace\\Ninja_CRM\\src\\test\\resources\\report\\extendReport.html");
		esp.config().setDocumentTitle("CRM");
		esp.config().setReportName("ninzaCRM");
		esp.config().setTheme(Theme.DARK);
		
//		Setting the report	
		report = new ExtentReports();
		report.attachReporter(esp);
		report.setSystemInfo("Browser", "Chrome");
		
		ISuiteListener.super.onStart(suite);
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();  // it will save the report
		ISuiteListener.super.onFinish(suite);
	}

	@Override
	public void onTestStart(ITestResult result) {
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO," test case Started");
		Reporter.log(result.getMethod().getMethodName() + " test case Started", true);
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS," test case Success");
		test.log(Status.PASS,"<button> Pass </button>");
		Reporter.log(result.getMethod().getMethodName() + " test case Success", true);
		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.log(Status.FAIL," test case Failure");
		Reporter.log(result.getMethod().getMethodName() + " test case Failure", true);
		ITestListener.super.onTestFailure(result);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP," test case Skipped");
		Reporter.log(result.getMethod().getMethodName() + " test case Skipped", true);
		ITestListener.super.onTestSkipped(result);
	}	

}
