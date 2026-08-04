package com.automation.SauceDemoAutomation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductdetailsPage {
	private WebDriver driver;
	private WebDriverWait wait;
 @FindBy (xpath="//select[@class='product_sort_container']")
 private WebElement priceSort;
 

 
 public void SortingPrice() throws InterruptedException
 {
	 wait.until(ExpectedConditions.elementToBeClickable(priceSort));
	 Select s1=new Select(priceSort);
s1.selectByVisibleText("Price (high to low)");
 }
 
public ProductdetailsPage(WebDriver driver) 
{
	this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	PageFactory.initElements(driver, this); 

}
}

 