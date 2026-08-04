package com.automation.SauceDemoAutomation;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
	private WebDriver driver;
	private WebDriverWait wait;

	
	@FindBy (xpath="//input[@id='first-name']")
	 private WebElement Clickingonfirst;
	
	@FindBy (xpath="//input[@id='last-name']")
	 private WebElement Clickingonsecond;
	
	@FindBy (xpath="//input[@data-test='postalCode']")
	 private WebElement Enterpostalcode;
	
	@FindBy (xpath="//input[@id='continue']")
	 private WebElement CickingonContinue;
	
	@FindBy (xpath="//button[@id='finish']")
	 private WebElement CickingonFinish;
	public void ClickingOnfirst() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(Clickingonfirst));
		Clickingonfirst.sendKeys("Krishnaveni");;

	}
	public void ClickingOnsecond() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(Clickingonsecond));
		Clickingonsecond.sendKeys("M");;

	}
	public void ClickingOnpostalcode() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(Enterpostalcode));
		Enterpostalcode.sendKeys("500072");
	}
	
	public void ClickingOnContinue() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(CickingonContinue));
		CickingonContinue.click();
		
	}
	public void ClickingOnfinish() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(CickingonFinish));
		CickingonFinish.click();

	}
	 public CheckoutPage(WebDriver driver) {

	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        PageFactory.initElements(driver, this);
	    }

}
