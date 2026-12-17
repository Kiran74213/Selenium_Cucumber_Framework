package kiran.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
// When we have doubt that the test might fail then it will RERUN the test again (only those test will RERUN in which the annotation is present retryAnalyzer=Retry.class )
public class Retry implements IRetryAnalyzer{

	
	private int count = 0;
	private int maxTry = 1;
	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		
		if(count < maxTry) {
			count++;
			return true;
		}
		return false;
		
	}
	
	
}
