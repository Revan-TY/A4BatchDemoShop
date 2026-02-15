package demoshop.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import demoshop.qa.utils.SelectUtil;
import demoshop.qa.utils.WaitUtil;

public class ShoppingCartPage {

	private By CountryDropdown = By.id("CountryId");
	private By estimateshipping = By.id("estimateshipping");
	private By termsofservice = By.id("termsofservice");
	private By checkout = By.id("checkout");
	private WebDriver driver;

	public ShoppingCartPage(WebDriver driver) {
		this.driver = driver;
	}

	public void selectCountry(String text) {
		SelectUtil.selectByVisibleText(CountryDropdown, text);
	}

	public void clickestimateshipping() {
		WaitUtil.checkElementisVisible(estimateshipping).click();
	}

	public void clicktermsofservice() {
		WaitUtil.checkElementisVisible(termsofservice).click();
	}

	public void clickcheckout() {
		WaitUtil.checkElementisVisible(checkout).click();
	}

}
