package objectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {

		this.driver = driver;
	}

	By extend = By.xpath("//span[text()='Extend']");
	By get_word = By.xpath("//a[contains(text(),'Get WordPress')]");

	By community = By.xpath("//span[text()='Community']");
	By photo = By.xpath("//span[text()='Photo Directory']");

	public void mouseOver() {
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(extend)).build().perform();
		;

		driver.findElement(get_word).click();
	}

	public void photoDirectoryClick() {
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(community)).moveToElement(driver.findElement(photo)).click().build()
				.perform();
	}

}
