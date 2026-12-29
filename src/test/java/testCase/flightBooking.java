package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import model.Flight;
import pageObject.flightsPage;
import pageObject.homePage;
import testBase.baseClass;
import utilities.projectPaths;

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
		Assert.assertTrue(heading.contains("Flights from "+fromCity+" to "+toCity), "Search results page is not displayed.");
		System.out.println("Search results page is displayed: " + heading);
		Assert.assertTrue(fp.getFlights().size() > 0, "No flights found for the selected route.");
}
    @Test (description = "Step 2: Analyse flights and choose the cheapest one", dependsOnMethods = "searchFlights")
    public void chooseCheapestFlight() {
		flightsPage fp = new flightsPage(driver);
		Flight cheapestFlight = fp.getFlights().stream()
				.min((f1, f2) -> f1.price().compareTo(f2.price()))
				.orElseThrow(() -> new RuntimeException("No flights found."));
		
		// Choose the cheapest flight
		fp.choose(cheapestFlight);
		System.out.println("Cheapest flight chosen: " + cheapestFlight);
		
		// Verify that the flight details page is displayed
		String heading = fp.getHeading().getText();
		Assert.assertTrue(heading.contains("Flight Details"), "Flight details page is not displayed.");
	}
    
}