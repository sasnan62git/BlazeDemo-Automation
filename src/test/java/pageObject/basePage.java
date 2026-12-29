package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.util.List;

public class basePage {

	protected WebDriver driver;
	protected WebDriverWait wait;
	
	//Constructor

	public basePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
		
	}	
	protected List<WebElement> allVisible(By locator) {
	    return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}
}
