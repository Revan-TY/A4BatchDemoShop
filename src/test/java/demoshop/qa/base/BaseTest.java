package demoshop.qa.base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import demoshop.qa.constants.ApplicationConstants;
import demoshop.qa.driver.DriverFactory;
import demoshop.qa.utils.ReadPropertyUtil;

public class BaseTest implements ApplicationConstants {
	public static WebDriver driver;

	@Parameters("browser")
	@BeforeMethod
	public void setup(@Optional String browser) throws IOException {
		if (browser == null) {
			browser = ReadPropertyUtil.getProperty("browser");
		}
		boolean headless = Boolean.parseBoolean(ReadPropertyUtil.getProperty("headless"));
		DriverFactory.initDriver(browser,headless); 
		driver = DriverFactory.getDriver();
		DriverFactory.getDriver().manage().window().maximize();
		DriverFactory.getDriver().get(ReadPropertyUtil.getProperty("url"));
	}

	@AfterMethod
	public void tearDown() {
	DriverFactory.quitBrowser();
		//System.out.println("browser close");
	}

}
