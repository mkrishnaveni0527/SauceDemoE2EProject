package utility;

import java.time.Duration;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest extends ListenerLogic{
@Parameters("browser")
	@BeforeMethod
	public void luanchBrowser(String browser) throws InterruptedException
	{

	EdgeOptions options = new EdgeOptions();
	 options.addArguments("--headless=new");
     options.addArguments("--disable-gpu");
     options.addArguments("--window-size=1920,1080");
     options.addArguments("--no-sandbox");
     options.addArguments("--disable-dev-shm-usage");

		driver=new EdgeDriver(options);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		 wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/"));

	}
	@AfterMethod
	public void quiteBrowser() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}

}
//Test Git