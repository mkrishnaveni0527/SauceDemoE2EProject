package utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryLogic   implements IRetryAnalyzer {
	int initialCount=0;
	int retryCount=0;
		@Override
		public boolean retry(ITestResult result) {
			// TODO Auto-generated method stub
			if(initialCount<retryCount) {
				initialCount++;
				return true;
			}
			return false;
		}
}


