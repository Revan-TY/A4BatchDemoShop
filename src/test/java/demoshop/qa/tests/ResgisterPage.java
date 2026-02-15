package demoshop.qa.tests;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import demoshop.qa.base.BaseTest;
import demoshop.qa.pages.HomePage;
import demoshop.qa.pages.RegisterPage;
import demoshop.qa.utils.AllureUtils;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

public class ResgisterPage extends BaseTest {

	private static Logger log = (Logger) LogManager.getLogger(RegisterPage.class);
	@Test // (retryAnalyzer = demoshop.qa.listenser.RetryAnalyzer.class)
	@Severity(SeverityLevel.CRITICAL)
	@Description("user should able to register with valid email id ")
	public void registerUser() {
		String email = RandomStringUtils.randomAlphanumeric(5) + "@gmail.com";
		HomePage homepage = new HomePage(driver);
		homepage.clickRegisterButton();
		log.info("i am in Register Page");
		RegisterPage registerpage = new RegisterPage(driver);
		AllureUtils.attachLog("user registeration using email : " + email);
		log.info("i am starting registration of user");
		registerpage.register("M", "admin", "test", email, "testadmi12", "testadmi12");
		String ER = "Your registration completed";
		String AR = registerpage.checkSuccuestext();
		Assert.assertEquals(AR, ER);
		log.info("---user registered succuesfully----");
		AllureUtils.attachLog(AR);

	}

	

}
