package pageObject;

import pageObject.basePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;

public class confirmationPage extends basePage {
	@FindBy (tagName = "h1") public WebElement heading;
	

    public confirmationPage(WebDriver driver) {
        super(driver);
    }

    public WebElement getHeading() {
        return wait.until(ExpectedConditions.visibilityOf(heading));
    }

    public String getBookingId() {
        return valueOf("Id");
    }

    public String getMaskedCardNumber() {
        return valueOf("Card Number");
    }

    /** The page shows amounts such as "555 USD". */
    public BigDecimal getAmount() {
        return new BigDecimal(valueOf("Amount").replaceAll("[^0-9.]", ""));
    }

    protected String text(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText().trim();
    }
    private String valueOf(String label) {
        return text(By.xpath("//td[normalize-space()='" + label + "']/following-sibling::td"));
    }
}
