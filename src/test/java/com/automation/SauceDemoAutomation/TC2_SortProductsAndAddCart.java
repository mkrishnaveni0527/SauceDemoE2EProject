package com.automation.SauceDemoAutomation;

import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.RetryLogic;

public class TC2_SortProductsAndAddCart extends BaseTest{

@Test(retryAnalyzer=RetryLogic.class)
public void SortProductsAndAddCart() throws InterruptedException
{
	Reporter.log("Browser launched successfully");
	HomePage homepage=new HomePage(driver);
	homepage.EnterUsername();
	homepage.EnterPassward();
	homepage.LoginButton();
	Reporter.log("User successfully login");

	ProductdetailsPage product=new ProductdetailsPage(driver);
	product.SortingPrice();
	Reporter.log("Sorting the price high to low successfully");

	
}
}