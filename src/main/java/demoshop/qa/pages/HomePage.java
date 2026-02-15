package demoshop.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import demoshop.qa.utils.WaitUtil;

public class HomePage {
	private WebDriver driver;

	private By register = By.xpath("//a[@class='ico-register']");
	private By books = By.xpath("//ul[@class='top-menu']/descendant::a[1]");
	private By Shopping_cart = By.xpath("//span[.='Shopping cart']");

	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	public void clickRegisterButton() {
		WaitUtil.checkElementisVisible(register).click();
	}

	public void clickOnBooks() {
		WaitUtil.checkElementisVisible(books).click();
	}

	public void clickOnShoppingCart() {
		WaitUtil.checkElementisVisible(Shopping_cart).click();
	}
}