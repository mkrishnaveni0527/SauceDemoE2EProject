package com.automation.SauceDemoAutomation;

import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.RetryLogic;

public class TC4_CheckoutScreen extends BaseTest{

@Test(retryAnalyzer=RetryLogic.class)
public void AddtoCartAndRemove() throws InterruptedException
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

	SearchResualtPage searchresult=new SearchResualtPage(driver);
	searchresult.ClickingOn1stProduct();
	searchresult.ClickingOnAddtoCart();
	Reporter.log("Added the product to cart successfully");
	
	searchresult.ClickingOnCartcontainer();
	Reporter.log("Verify the product is added to cart successfully");
	searchresult.ClickingOncheckout();
	Reporter.log("Clicking on checkout successfully"); 

	CheckoutPage checkoutpage=new CheckoutPage(driver);
	checkoutpage.ClickingOnfirst();
	checkoutpage.ClickingOnsecond();
	checkoutpage.ClickingOnpostalcode();
	checkoutpage.ClickingOnContinue();
	checkoutpage.ClickingOnfinish();
	Reporter.log("Clicking on checkout successfully"); 
	Reporter.log("Test Case Pass"); 


}
}
