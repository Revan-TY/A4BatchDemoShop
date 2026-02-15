package demoshop.qa.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import demoshop.qa.driver.DriverFactory;

public class ActionsUtil {

	public static Actions getActions() {
		return new Actions(DriverFactory.getDriver());
	}

	public static void mouseHovering(By locater) {
		WebElement element = WaitUtil.checkElementisVisible(locater);
		getActions().moveToElement(element).perform();
	}

	public static void doubleClick(By locater) {
		WebElement element = WaitUtil.checkElementisVisible(locater);
		getActions().doubleClick(element).perform();
	}

	public static void scrollByAmount(int x, int y) {
		getActions().scrollByAmount(x, y).perform();
	}

	public static void dragAndDrop(By srclocater, By dstlocater) {
		WebElement src = WaitUtil.checkElementisVisible(srclocater);
		WebElement dst = WaitUtil.checkElementisVisible(dstlocater);
		getActions().dragAndDrop(src, dst).perform();
	}

	public static void keyDown(By locater) {
		WebElement element = WaitUtil.checkElementisVisible(locater);
		getActions().keyDown(element, Keys.CONTROL).perform();
	}

	public static void rightClick(By locater) {
		WebElement element = WaitUtil.checkElementisVisible(locater);
		getActions().contextClick(element).perform();
	}

}
