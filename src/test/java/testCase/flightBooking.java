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

	private Flight cheapestFlight;

    @Test (description = "Step 1: Search flights")
    public void Search_Flights() {
    	
    	String fromCity = p.getProperty("fromCity");
    	
    	String toCity = p.getProperty("toCity");
				
		// Search for flights
    	homePage hp = new homePage(driver);
    	hp.searchFlights(fromCity, toCity);
		
		// Verify that the search results page is displayed
    	flightsPage fp = new flightsPage(driver);
    	
    	String heading = fp.getHeading().getText();    
    	
		Assert.assertTrue(heading.contains("Flights from Boston to London:"), "Search results page is not displayed.");
		
		System.out.println("Search results page is displayed: " + heading);
		
		ReportLogger.info("Search results page is displayed: " + heading);
		
		Assert.assertTrue(fp.getFlights().size() > 0, "No flights found for the selected route.");
}
    
    @Test(description = "Step 2: Analyze Flight Details", dependsOnMethods = "Search_Flights")
    public void Choose_Cheapest_Flight() {
    	
        flightsPage fp = new flightsPage(driver);
        
        List<Flight> flights = fp.getFlights();
        
        flights.forEach(flight -> ReportLogger.info("Available: " + flight));

        cheapestFlight = flights.stream()
                .min((f1, f2) -> f1.price().compareTo(f2.price()))
                .orElseThrow(() -> new AssertionError("No flights found."));

        ReportLogger.info("Cheapest flight chosen: " + cheapestFlight);
        
        fp.choose(cheapestFlight);

        purchasePage pp = new purchasePage(driver);
        
        String heading = pp.getHeading().getText();
        
        Assert.assertTrue(heading.contains("Your flight from TLV to SFO has been reserved."), "Purchase page is not displayed: " + heading);
    }

    @Test(description = "Step 3: Purchase the cheapest flight", dependsOnMethods = "Choose_Cheapest_Flight")
    public void Purchase_Cheapest_Flight() {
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

    @Test(description = "Step 4a: Booking ID and masked card", dependsOnMethods = "Purchase_Cheapest_Flight")
    public void verify_Booking_Details() {
    	
    	confirmationPage cp = new confirmationPage(driver);
        String bookingId = cp.getBookingId();
        String card = cp.getMaskedCardNumber();
        ReportLogger.info("Booking ID: " + bookingId);
        ReportLogger.info("Amount: " + cp.getAmount() + " USD");
        ReportLogger.info("Card: " + card);

        Assert.assertFalse(bookingId.isBlank(), "Booking ID was not generated");
        Assert.assertTrue(card.matches("x{12}\\d{4}"), "Card number is not masked: " + card);
    }

    @Test(description = "Step 4b: Amount matches the selected fare", dependsOnMethods = "Purchase_Cheapest_Flight")
    public void verify_Amount_Matches_SelectedFare() {
    	
    confirmationPage cp = new confirmationPage(driver);
        Assert.assertEquals(cp.getAmount().compareTo(cheapestFlight.price()), 0,
                "Charged amount " + cp.getAmount()+ " does not match selected fare " + cheapestFlight.price());
    }
   
    
}