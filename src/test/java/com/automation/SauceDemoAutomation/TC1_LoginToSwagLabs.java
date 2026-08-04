package com.automation.SauceDemoAutomation;

import java.awt.AWTException;

import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.RetryLogic;

public class TC1_LoginToSwagLabs extends BaseTest{

@Test(retryAnalyzer=RetryLogic.class)
public void login() throws InterruptedException, AWTException
{
	Reporter.log("Browser launched successfully");
	HomePage homepage=new HomePage(driver);
	homepage.EnterUsername();
	homepage.EnterPassward();
	homepage.LoginButton();
	Reporter.log("User successfully login");

	
}
}
