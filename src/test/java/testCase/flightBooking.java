package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.homePage;
import testBase.baseClass;
import utilities.projectPaths;

public class flightBooking extends baseClass {


    @Test
    public void searchFlights() {
    	String fromCity = p.getProperty("fromCity");
    	String toCity = p.getProperty("toCity");
				
		// Search for flights
    	homePage hp = new homePage(driver);
    	hp.searchFlights(fromCity, toCity);
		
		// Verify that the search results page is displayed
		Assert.assertTrue(driver.getTitle().contains("BlazeDemo - reserve"), "Search results page is not displayed.");

}
}