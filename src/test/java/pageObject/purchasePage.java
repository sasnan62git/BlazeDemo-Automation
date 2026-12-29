package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import model.Passenger;

public class purchasePage extends basePage {

    @FindBy(tagName = "h2") private WebElement heading;
    @FindBy(id = "inputName") private WebElement nameField;
    @FindBy(id = "address") private WebElement addressField;
    @FindBy(id = "city") private WebElement cityField;
    @FindBy(id = "state") private WebElement stateField;
    @FindBy(id = "zipCode") private WebElement zipField;
    @FindBy(id = "creditCardNumber") private WebElement cardNumberField;
    @FindBy(id = "creditCardMonth") private WebElement cardMonthField;
    @FindBy(id = "creditCardYear") private WebElement cardYearField;
    @FindBy(id = "nameOnCard") private WebElement cardHolderField;
    @FindBy(css = "input[type='submit']") private WebElement purchaseButton;

    public purchasePage(WebDriver driver) {
        super(driver);
    }

    public WebElement getHeading() {
        return wait.until(ExpectedConditions.visibilityOf(heading));
    }

    public void purchase(Passenger passenger) {
        type(nameField, passenger.name());
        type(addressField, passenger.address());
        type(cityField, passenger.city());
        type(stateField, passenger.state());
        type(zipField, passenger.zip());
        type(cardNumberField, passenger.cardNumber());
        type(cardMonthField, passenger.cardMonth());
        type(cardYearField, passenger.cardYear());
        type(cardHolderField, passenger.cardHolder());
        purchaseButton.click();
    }

    private void type(WebElement field, String value) {
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(field));
        field.clear();
        field.sendKeys(value);
    }
}