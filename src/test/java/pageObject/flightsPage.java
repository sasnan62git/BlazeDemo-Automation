package pageObject;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import model.Flight;

public class flightsPage extends basePage {
	
	public flightsPage(WebDriver driver) {
        super(driver);
    }

	@FindBy(tagName = "h3") public WebElement heading;
    private final By rows = By.cssSelector("table.table tbody tr");
    private final By cells = By.tagName("td");
    private final By chooseButton = By.cssSelector("input[type='submit']");

  

    public WebElement getHeading() {
        return wait.until(ExpectedConditions.visibilityOf(heading));
    }
	
    /** Columns: Choose, Flight #, Airline, Departs, Arrives, Price. */
    public List<Flight> getFlights() {
        List<WebElement> flightRows = allVisible(rows);
        List<Flight> flights = new ArrayList<>();

        for (int i = 0; i < flightRows.size(); i++) {
            List<WebElement> columns = flightRows.get(i).findElements(cells);
            String price = columns.get(5).getText().replaceAll("[^0-9.]", "");

            flights.add(new Flight(
                    i,
                    columns.get(2).getText().trim(),   // airline
                    columns.get(1).getText().trim(),   // flight number
                    new BigDecimal(price)));
        }
        return flights;
        
        
    }

    public flightsPage choose(Flight flight) {
        allVisible(rows).get(flight.rowIndex()).findElement(chooseButton).click();
        return new flightsPage(driver);
    }
}

