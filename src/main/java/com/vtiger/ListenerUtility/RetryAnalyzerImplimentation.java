package com.vtiger.ListenerUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplimentation implements IRetryAnalyzer
{
	int count=0;
	int fcount=3;
	@Override
	public boolean retry(ITestResult result) {
		
		while(count<fcount)
		{
			count++;
			return true;
		}
		return false;
	}

}
