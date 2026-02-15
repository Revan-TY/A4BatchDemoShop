package demoshop.qa.tests;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import demoshop.qa.base.BaseTest;
import demoshop.qa.pages.BooksPage;
import demoshop.qa.pages.CheckoutPage;
import demoshop.qa.pages.HomePage;
import demoshop.qa.pages.RegisterPage;
import demoshop.qa.pages.ShoppingCartPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

@Epic("DemoShop application")
public class TestCase02 extends BaseTest {

	private static Logger log = LogManager.getLogger(TestCase02.class);

	@Test
	@Feature("checkOut feature ")
	@Description(" user should be able order a product successfully   ")
	@Severity(SeverityLevel.BLOCKER)
	public void checkOut() {
		String email = RandomStringUtils.randomAlphanumeric(5) + "@gmail.com";

	HomePage hp = new HomePage(driver);
	// RegisterPage rp = new RegisterPage(driver);
	RegisterPage rp = new RegisterPage(driver);
	BooksPage books = new BooksPage(driver);
	ShoppingCartPage cart = new ShoppingCartPage(driver);
	CheckoutPage CheckoutPage = new CheckoutPage(driver);
	hp.clickRegisterButton();
	log.info("Registeration has started");
		rp.register("M", "admin", "test", email, "testadmi12", "testadmi12");
		log.info("user registered");
		hp.clickOnBooks();
		books.clickfirst_Addtocart();
		log.info("products added to cart successfully");
		hp.clickOnShoppingCart();
		cart.selectCountry("India");
		cart.clicktermsofservice();
		cart.clickcheckout();
		log.info("checkout process started");
		CheckoutPage.billingaddress("India", "banglore", "raj", "580010", "9877689");
		CheckoutPage.clickShippingAddressContinue();
		log.info("Shipping Address confirmed");
		CheckoutPage.clickShippingmethodContinue();
		CheckoutPage.clickPaymentsCashOnDelivery();
		log.info("Slected the payment method");
		CheckoutPage.clickPaymentMethodContinue();
		CheckoutPage.clickonClickPaymentInfo();
		CheckoutPage.clickOnConfirm();
		String AR = CheckoutPage.getSuccessMsg();
		String ER = "Your order has been successfully processed!";
		Assert.assertEquals(AR, ER);
		log.info("Order confirmed Successfully");

	}

}
