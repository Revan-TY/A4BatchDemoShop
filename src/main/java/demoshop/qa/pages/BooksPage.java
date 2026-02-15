package demoshop.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import demoshop.qa.utils.WaitUtil;
import io.qameta.allure.Step;

public class BooksPage {
      private WebDriver driver;
	
	private By first_Addtocart = By.xpath("(//input[@value='Add to cart'])[1]");

	public BooksPage(WebDriver driver) {
		this.driver = driver;
	}

	@Step("product added to cart")
	public void clickfirst_Addtocart() {
		WaitUtil.checkElementisVisible(first_Addtocart).click();
	}
	
	
	
}
