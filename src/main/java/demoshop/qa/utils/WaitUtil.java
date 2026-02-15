package demoshop.qa.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import demoshop.qa.constants.ApplicationConstants;
import demoshop.qa.driver.DriverFactory;

public class WaitUtil implements ApplicationConstants {

	public static WebElement checkElementisVisible(By locater) {
		return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(Timeout))
				.until(ExpectedConditions.visibilityOfElementLocated(locater));

	}

}