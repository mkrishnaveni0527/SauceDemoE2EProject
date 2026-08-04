package com.automation.SauceDemoAutomation;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResualtPage {
	private WebDriver driver;
	private WebDriverWait wait;

	@FindBy (xpath="//a[@id='item_4_img_link']")
	 private WebElement ClickingonProduct;

	@FindBy (xpath="//button[@id='add-to-cart']")
	 private WebElement ClickingonAddtoCart;
	
	@FindBy (xpath="//div[@id='shopping_cart_container']")
	 private WebElement ClickingonCart;
	
	@FindBy (xpath="//button[@id='checkout']")
	 private WebElement Clickingoncheckout;
	
	/*@FindBy (xpath="//button[@id='remove-sauce-labs-backpack']")
	 private WebElement RemovefromCart;*/

		public void ClickingOn1stProduct() throws InterruptedException
		{
			wait.until(ExpectedConditions.elementToBeClickable(ClickingonProduct));
			ClickingonProduct.click();
			wait.until(ExpectedConditions.numberOfWindowsToBe(1));


		Set<String> handles=driver.getWindowHandles();
		if (handles.size() > 1) {
		Iterator <String> id=handles.iterator();
				String parentid=id.next();
			String childid=	id.next();
		    driver.switchTo().window(childid);
		}
		}
		public void ClickingOnAddtoCart() throws InterruptedException
		{
			wait.until(ExpectedConditions.elementToBeClickable(ClickingonAddtoCart));
			ClickingonAddtoCart.click();

		}
		
		public void ClickingOnCartcontainer() throws InterruptedException
		{
			wait.until(ExpectedConditions.elementToBeClickable(ClickingonCart));
			ClickingonCart.click();

		}
		public void ClickingOncheckout() throws InterruptedException
		{
			wait.until(ExpectedConditions.elementToBeClickable(Clickingoncheckout));
			Clickingoncheckout.click();

		}
		/*public void RemoveFromCart() throws InterruptedException
		{
			wait.until(ExpectedConditions.elementToBeClickable(RemovefromCart));
			RemovefromCart.click();

		}*/
		
		 public SearchResualtPage(WebDriver driver) {

		        this.driver = driver;
		        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        PageFactory.initElements(driver, this);
		    }

}
