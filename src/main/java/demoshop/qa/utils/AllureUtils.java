package demoshop.qa.utils;

import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import demoshop.qa.driver.DriverFactory;
import io.qameta.allure.Allure;

public class AllureUtils {
	public static void attachScreenShot() {
		byte[] ss = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
		Allure.addAttachment("screenshot", new ByteArrayInputStream(ss));
	}

	public static void attachLog(String log) {
		Allure.addAttachment("execution log", new String(log));
	}

}
