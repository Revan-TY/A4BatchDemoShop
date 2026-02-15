package demoshop.qa.listenser;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import demoshop.qa.utils.AllureUtils;

public class AllureTestNgListener implements ITestListener
{
	

	public void onStart(ITestContext context)
	{
		System.out.println("EXECUTION STARTED");
	}
	
	public void onTestStart(ITestResult result)
	{
		System.out.println("Execution started for : "+result.getName());
	}
	public void onTestSuccess(ITestResult result)
	{
		System.out.println(result.getName()+" PASSED ");
	}
	@Override
	public void onTestFailure(ITestResult result)
	{
		AllureUtils.attachScreenShot();
		System.out.println(result.getName()+" FAILED ");
		//AllureUtils.attachPageSource();
	}
	public void onTestSkipped(ITestResult result)
	{
		System.out.println(result.getName()+" SKIPPED ");
	}
	public void onFinish(ITestContext context)
	{
		System.out.println("EXECUTION FINISHED");
	}
}
