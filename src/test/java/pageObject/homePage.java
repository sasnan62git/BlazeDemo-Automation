package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class homePage extends basePage {
	
	 public homePage(WebDriver driver) {
	        super(driver);
	    }
   
	 //Locators
    @FindBy(name = "fromPort") public WebElement from;

    @FindBy(name = "toPort") public WebElement to;

    @FindBy(xpath = "//input[@value='Find Flights']") public WebElement findFlightsButton;

    
    //Select Departure City
    public void selectFromCity(String departureCity) {
        wait.until(ExpectedConditions.visibilityOf(from));
        new Select(from).selectByVisibleText(departureCity);
    }

    
    //Select Destination City
    public void selectToCity(String destinationCity) {
        wait.until(ExpectedConditions.visibilityOf(to));
        new Select(to).selectByVisibleText(destinationCity);
    }

    public void clickFind() {
        wait.until(ExpectedConditions.elementToBeClickable(findFlightsButton)).click();
    }
    
    //Search Flights
    public void searchFlights(String departureCity, String destinationCity) {
        selectFromCity(departureCity);
        selectToCity(destinationCity);
        clickFind();
    }
    
}