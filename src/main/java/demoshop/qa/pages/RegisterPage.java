
package demoshop.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import demoshop.qa.utils.WaitUtil;
import io.qameta.allure.Step;

public class RegisterPage {

	private WebDriver driver;

	private By g_male = By.id("gender-male");
	private By g_female = By.id("gender-female");
	private By firstName = By.id("FirstName");
	private By lastName = By.name("LastName");
	private By email = By.name("Email");
	private By password = By.name("Password");
	private By confirmPassword = By.id("ConfirmPassword");
	private By register_button = By.id("register-button");
	private By registermsg = By.xpath("//div[@class='result']");
//	private By dropdown =By.id("country");

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
	}

	public void clickMale_rb() {
		WaitUtil.checkElementisVisible(g_male).click();
	}

	public void clickFemale_rb() {
		WaitUtil.checkElementisVisible(g_female).click();
	}

	public void enterFirstname(String text) {
		WaitUtil.checkElementisVisible(firstName).sendKeys(text);

	}

	public void enterLastName(String text) {
		WaitUtil.checkElementisVisible(lastName).sendKeys(text);

	}

	public void enterEmail(String text) {
		WaitUtil.checkElementisVisible(email).sendKeys(text);

	}

	public void enterPassword(String text) {
		WaitUtil.checkElementisVisible(password).sendKeys(text);

	}

	public void enterConfirmPassword(String text) {
		WaitUtil.checkElementisVisible(confirmPassword).sendKeys(text);
	}

	public void clickRegister() {
		WaitUtil.checkElementisVisible(register_button).click();
	}

	public String checkSuccuestext() {
		return WaitUtil.checkElementisVisible(registermsg).getText();
	}

	@Step("user registration ")
	public void register(String Gender, String firstname, String lastname, String email, String password,
			String confirmpassword) {
		if (Gender == "M") {
			clickMale_rb();
		} else {
			clickFemale_rb();
		}
		enterFirstname(firstname);
		enterLastName(lastname);
		enterEmail(email);
		enterPassword(password);
		enterConfirmPassword(confirmpassword);
		clickRegister();

	}
//usage of actionsUtil example
//	public void mouseHoverOnregister()
//	{
//		ActionsUtil.mouseHovering(register_button);
//	}
//	
	// usage od selectUtil example
//	public void countryDropdown(String text)
//	{
//		SelectUtil.selectByVisibleText(dropdown,text);
//	}

//	public List<WebElement> countryDropdownOptions()
//	{
//		return SelectUtil.fetchAllOptions(dropdown);
//	}

}