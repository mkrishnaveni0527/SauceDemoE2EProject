package com.automation.SauceDemoAutomation;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	private WebDriver driver;
	private WebDriverWait wait;
 @FindBy (id="user-name")
 private WebElement username;
 
 @FindBy(id="password")
 private WebElement passward;
 
 @FindBy(id="login-button")
 private WebElement login;
 
 public void EnterUsername() throws InterruptedException
 {
	 wait.until(ExpectedConditions.visibilityOf(username));
	 username.sendKeys("standard_user");
 
}
 public void EnterPassward() throws InterruptedException
 {
	 wait.until(ExpectedConditions.visibilityOf(passward));
	 passward.sendKeys("secret_sauce");
 
}
 public void LoginButton() throws InterruptedException
 {
	 wait.until(ExpectedConditions.elementToBeClickable(login));
	 login.click();
}

public HomePage(WebDriver driver)
{
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    PageFactory.initElements(driver, this);
}
}