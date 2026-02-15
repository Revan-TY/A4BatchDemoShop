package demoshop.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import demoshop.qa.utils.SelectUtil;
import demoshop.qa.utils.WaitUtil;

public class CheckoutPage {

	private By BillingNewAddress_CountryId = By.id("BillingNewAddress_CountryId");
	private By BillingNewAddress_City = By.id("BillingNewAddress_City");
	private By BillingNewAddress_Address1 = By.id("BillingNewAddress_Address1");
	private By BillingNewAddress_ZipPostalCode = By.id("BillingNewAddress_ZipPostalCode");
	private By BillingNewAddress_PhoneNumber = By.id("BillingNewAddress_PhoneNumber");
	private By Continuebtn = By.xpath("//input[@title='Continue' and @onclick='Billing.save()']");
	private By onClickShipping = By.xpath("//input[@onclick='Shipping.save()']");
	private By onClickShippingmethod = By.xpath("//input[@onclick='ShippingMethod.save()']");
	private By PaymentsCashOnDelivery = By.xpath("//input[@value='Payments.CashOnDelivery']");
	private By onClickPaymentMethod = By.xpath("//input[@onclick='PaymentMethod.save()']");
	private By onClickPaymentInfo = By.xpath("//input[@onclick='PaymentInfo.save()']");
	private By onClickConfirm = By.xpath("//input[@value='Confirm']");
	private By successmsg = By.xpath("//div[@class='title']/strong");

	private WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
	}

	public void billingaddress(String text, String BillingNewAddressCity, String BillingNewAddressAddress1,
			String BillingNewAddressZipPostalCode, String BillingNewAddressPhoneNumber) {
		WaitUtil.checkElementisVisible(BillingNewAddress_CountryId);
		SelectUtil.selectByVisibleText(BillingNewAddress_CountryId, text);
		driver.findElement(BillingNewAddress_City).sendKeys(BillingNewAddressCity);
		driver.findElement(BillingNewAddress_Address1).sendKeys(BillingNewAddressAddress1);
		driver.findElement(BillingNewAddress_ZipPostalCode).sendKeys(BillingNewAddressZipPostalCode);
		driver.findElement(BillingNewAddress_PhoneNumber).sendKeys(BillingNewAddressPhoneNumber);
		driver.findElement(Continuebtn).click();

	}

	public void clickShippingAddressContinue() {
		WaitUtil.checkElementisVisible(onClickShipping).click();

	}

	public void clickShippingmethodContinue() {
		WaitUtil.checkElementisVisible(onClickShippingmethod).click();

	}

	public void clickPaymentsCashOnDelivery() {
		WaitUtil.checkElementisVisible(PaymentsCashOnDelivery).click();

	}

	public void clickPaymentMethodContinue() {
		WaitUtil.checkElementisVisible(onClickPaymentMethod).click();

	}

	public void clickonClickPaymentInfo() {
		WaitUtil.checkElementisVisible(onClickPaymentInfo).click();

	}

	public void clickOnConfirm() {
		WaitUtil.checkElementisVisible(onClickConfirm).click();
	}

	public String getSuccessMsg() {
		return WaitUtil.checkElementisVisible(successmsg).getText();

	}

}
