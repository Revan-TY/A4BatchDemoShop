package demoshop.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import demoshop.qa.base.BaseTest;
import demoshop.qa.pages.HomePage;
import demoshop.qa.pages.RegisterPage;
import demoshop.qa.testdataprovider.ReadExcelData;

public class TestCase01 extends BaseTest {
	@Test(dataProvider = "registerdata", dataProviderClass = ReadExcelData.class)
	public void registerUser(String gender, String firstname, String lastname, String email, String password,
		String confirmpassword) {
		HomePage homepage = new HomePage(driver);
		homepage.clickRegisterButton();
		RegisterPage registerpage = new RegisterPage(driver);
		registerpage.register(gender, firstname, lastname, email, password, confirmpassword);
		String ER = "Your registration completed";
		String AR = registerpage.checkSuccuestext();
		Assert.assertEquals(AR, ER);
		System.out.println("Registration completed");
		// ActionsUtil.scrollByAmount(0,900);
	}
}
