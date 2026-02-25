package objectRepository;

import org.openqa.selenium.*;

public class CommunityPage {

	WebDriver driver;

	By Search = By.xpath("//input[@placeholder='Search photos']");
	By image = By.xpath("//li[contains(@class,'hentry')]");

	public CommunityPage(WebDriver driver) {
		this.driver = driver;
	}

	public void searchImage(String s) {
		driver.findElement(Search).sendKeys(s);
		driver.findElement(Search).sendKeys(Keys.ENTER);

	}

	public void isImageDisplayed() {
		int s = driver.findElements(image).size();
		if (s > 0) {
			System.out.println("True");
		} else {
			System.out.println("Error");
		}
	}
}
