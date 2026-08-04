package utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerLogic implements ITestListener {

	public static WebDriver driver;

	@Override
	public void onTestSuccess(ITestResult result) {
		ITestListener.super.onTestSuccess(result);
		TakesScreenshot ts=(TakesScreenshot) driver;
		File sorce=ts.getScreenshotAs(OutputType.FILE);
		
		File destination=new File("C:\\Users\\krishna\\eclipse-workspace\\SauceDemoE2E\\SauceDemoAutomation\\test-output\\Screenshots\\Pass\\TestCase"+result.getName()+".png");
		try {
			FileHandler.copy(sorce, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		ITestListener.super.onTestFailure(result);
		ITestListener.super.onTestSuccess(result);
		TakesScreenshot ts=(TakesScreenshot) driver;
		File sorce=ts.getScreenshotAs(OutputType.FILE);
		
		File destination=new File("C:\\Users\\krishna\\eclipse-workspace\\SauceDemoE2E\\SauceDemoAutomation\\test-output\\Screenshots\\Fail\\TestCase2"+result.getName()+".png");
		try {
			FileHandler.copy(sorce, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
