package objectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GetWordPressPage {

	WebDriver driver;

	public GetWordPressPage(WebDriver driver) {
		this.driver = driver;

	}

	By head = By.xpath("//h1[text()='Get WordPress']");

	public String isWordVisisble() {
		return driver.findElement(head).getText();

	}
}
