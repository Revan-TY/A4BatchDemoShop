package demoshop.qa.utils;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectUtil {

	public static Select getSelect(By locater) {
		WebElement dropdown = WaitUtil.checkElementisVisible(locater);
		return new Select(dropdown);
	}

	public static void selectByVisibleText(By locater, String text) {
		getSelect(locater).selectByVisibleText(text);
	}

	public static void selectByIndex(By locater, int index) {
		getSelect(locater).selectByIndex(index);
	}

	public static void deselectByIndex(By locater, int index) {
		getSelect(locater).deselectByIndex(index);
	}

	public static void deselectbyVisibletext(By locater, String text) {
		getSelect(locater).deselectByVisibleText(text);
	}

	public static List<WebElement> fetchAllOptions(By locater) {
		return getSelect(locater).getOptions();
	}

}
