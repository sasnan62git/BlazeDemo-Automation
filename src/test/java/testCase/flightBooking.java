package testCase;

import java.util.List;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import model.Flight;
import model.Passenger;
import pageObject.confirmationPage;
import pageObject.flightsPage;
import pageObject.homePage;
import pageObject.purchasePage;
import testBase.baseClass;
import utilities.ReportLogger;

public class flightBooking extends baseClass {


    @Test (description = "Step 1: Search flights")
    public void searchFlights() {
    	
    	String fromCity = p.getProperty("fromCity");
    	
    	String toCity = p.getProperty("toCity");
				
		// Search for flights
    	homePage hp = new homePage(driver);
    	hp.searchFlights(fromCity, toCity);
		
		// Verify that the search results page is displayed
    	flightsPage fp = new flightsPage(driver);
    	
    	String heading = fp.getHeading().getText();    
    	
		Assert.assertTrue(heading.contains("Your flight from TLV to SFO has been reserved."), "Search results page is not displayed.");
		
		ReportLogger.info("Search results page is displayed: " + heading);
		
		Assert.assertTrue(fp.getFlights().size() > 0, "No flights found for the selected route.");
}
    
    @Test(description = "Step 2: Analyze Flight Details", dependsOnMethods = "searchFlights")
    public void chooseCheapestFlight() {
        flightsPage fp = new flightsPage(driver);
        List<Flight> flights = fp.getFlights();
        flights.forEach(flight -> ReportLogger.info("Available: " + flight));

        Flight cheapestFlight = flights.stream()
                .min((f1, f2) -> f1.price().compareTo(f2.price()))
                .orElseThrow(() -> new AssertionError("No flights found."));

        ReportLogger.info("Cheapest flight chosen: " + cheapestFlight);
        fp.choose(cheapestFlight);

        purchasePage pp = new purchasePage(driver);
        String heading = pp.getHeading().getText();
        Assert.assertTrue(heading.contains("has been reserved"),
                "Purchase page is not displayed: " + heading);
    }

    @Test(description = "Step 3: Purchase the cheapest flight", dependsOnMethods = "chooseCheapestFlight")
    public void purchaseCheapestFlight() {
        String passengerName = name();

        Passenger passenger = new Passenger(passengerName, randomAddress(), city(), state(),
                zip(), cardNumber(), month(), year(), passengerName);

        ReportLogger.info("Passenger: " + passenger.name());

        purchasePage pp = new purchasePage(driver);
        
        pp.purchase(passenger);

        confirmationPage cp = new confirmationPage(driver);
        
        String heading = cp.getHeading().getText();
        
        Assert.assertTrue(heading.contains("Thank you for your purchase today!"), "Confirmation page is not displayed: " + heading);
    }
/*
    @Test(description = "Step 4a: Booking ID and masked card",
            dependsOnMethods = "purchaseCheapestFlight")
    public void verifyBookingDetails() {
        String bookingId = confirmation.getBookingId();
        String card = confirmation.getMaskedCardNumber();
        ReportLogger.info("Booking ID: " + bookingId);
        ReportLogger.info("Amount: " + confirmation.getAmount() + " USD");
        ReportLogger.info("Card: " + card);

        Assert.assertFalse(bookingId.isBlank(), "Booking ID was not generated");
        Assert.assertTrue(card.matches("x{12}\\d{4}"), "Card number is not masked: " + card);
    }

    @Test(description = "Step 4b: Amount matches the selected fare",
            dependsOnMethods = "purchaseCheapestFlight")
    public void verifyAmountMatchesSelectedFare() {
        Assert.assertEquals(confirmation.getAmount().compareTo(cheapest.price()), 0,
                "Charged amount " + confirmation.getAmount()
                        + " does not match selected fare " + cheapest.price());
    }
    */
    
}