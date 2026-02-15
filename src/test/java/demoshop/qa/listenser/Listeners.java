package demoshop.qa.listenser;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener {

	public void onStart(ITestContext context) {
		System.out.println 
		("Test Execution Started");
	}

	public void onTestStart(ITestResult result) {
		System.out.println(result.getName() + " Execution started");
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println (result.getName() + " " + " PASSED ");
	}

	public void onTestFailure(ITestResult result) {
	

		System.out.println (result.getName() + " FAILED ");
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println (result.getName() + " " + " SKIPPED ");
	}

	public void onFinish(ITestContext context) {
		System.out.println (" Test Execution Finished ");
	}
}
