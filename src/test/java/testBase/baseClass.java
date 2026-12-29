package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.ThreadLocalRandom;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Listeners;
import utilities.ExtentReportManager;

import utilities.projectPaths;
@Listeners(utilities.ExtentReportManager.class)

public class baseClass {
	
	
	public WebDriver getDriver() {
	    return driver;
	}
	
	public WebDriver driver;
		public Logger logger;   //Log4J
		public Properties p;
		
		
		static {
		    System.setProperty("log.path", projectPaths.LOGS_PATH);
		}
		
		@BeforeClass
		@Parameters({"os", "browser"})
		public void setup(@Optional("Windows") String os, @Optional("chrome") String browser) throws IOException
			{

			//loading properties file
			 FileReader file=new FileReader(projectPaths.CONFIG_PATH);
			 p=new Properties();
			 p.load(file);
			 
			//loading log4j 
			logger=LogManager.getLogger(this.getClass());
		
			//launching browser based on condition
			switch(browser.toLowerCase())
			{
			case "chrome": driver=new ChromeDriver(); break;
			case "edge": driver=new EdgeDriver(); break;
			case "firefox": driver=new FirefoxDriver(); break;
			default: System.out.println("No matching browser..");
						return;
			}

			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
			
			driver.get(p.getProperty("url"));
			driver.manage().window().maximize();
			

		}
		
	    @AfterClass
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
		

		public String name()
		{
			String generatedString=RandomStringUtils.randomAlphabetic(9);		
			return generatedString;
		}
		
		public String city()
		{
			String generatedString=RandomStringUtils.randomAlphabetic(6);		
			return generatedString;
		}
		
		public String state()
		{
			String generatedString=RandomStringUtils.randomAlphabetic(6);		
			return generatedString;
		}
		
		public String zip()
		{
			String generatedString=RandomStringUtils.randomNumeric(4);		
			return generatedString;
		}
		
		
		public String randomAddress()
		{
			String number=RandomStringUtils.randomNumeric(2);
			String block=RandomStringUtils.randomAlphabetic(1).toUpperCase();
			String street=RandomStringUtils.randomAlphabetic(7);		
			return (number+","+block+", "+street);
		}
		
		
		public String month() {
		    int month = java.util.concurrent.ThreadLocalRandom.current().nextInt(1, 13);
		    return String.format("%02d", month);
		}
		
		public String year() {
		    int current = java.time.Year.now().getValue();
		    return String.valueOf(
		            java.util.concurrent.ThreadLocalRandom.current().nextInt(current + 1, current + 6));
		}
		
		public String cardNumber() {
		    String[] testCards = {"4111111111111111", "4012888888881881", "4242424242424242"};
		    return testCards[ThreadLocalRandom.current().nextInt(testCards.length)];
		}
		
	}


