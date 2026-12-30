# BlazeDemo Flight Booking Automation

UI tests for the flight booking flow on [BlazeDemo](https://blazedemo.com), built with Java, Selenium, TestNG and Maven using the Page Object Model.

## Test flow

| Step | What it does |
|---|---|
| 1. Search flights | Selects departure and destination cities, checks the results heading and that flights are listed |
| 2. Choose cheapest flight | Reads all flights, logs them, selects the lowest price |
| 3. Purchase | Fills in passenger and card details and checks the confirmation message |

The steps depend on each other. If one fails, the later ones are skipped, so run the whole class, not a single method.

## Prerequisites

| Tool | Version | Check with |
|---|---|---|
| JDK | 17 or later | `java -version` |
| Maven | 3.9 or later recommended | `mvn -version` |
| Git | any recent | `git --version` |
| Browser | Chrome (default), Edge or Firefox | |

An internet connection is needed. Selenium Manager downloads a matching browser driver automatically.

## Setup

```bash
git clone <repository-url>
cd <project-folder>
mvn clean test-compile
```

**Eclipse:** File > Import > Maven > Existing Maven Projects, select the folder, then Maven > Update Project (Alt+F5).

## Configuration

Edit `src/test/resources/config.properties`:

```properties
url=blazedemo.com
```
Passenger details are generated at random by `baseClass`. Never put real card details in this project.

## Running the tests

Run these from the folder that contains `pom.xml`.

| Goal | Command |
|---|---|
| Run tests | `mvn clean test` |
| Run the booking class only | `mvn clean test "-Dtest=flightBooking"` |
| Run headless | `mvn clean test "-Dheadless=true"` |

`testng.xml` passes the `os` and `browser` parameters. Set `browser` there to `chrome`, `edge` or `firefox`. Without the file, the defaults are Windows and Chrome.

For `mvn clean test` to use `testng.xml`, the Surefire plugin in `pom.xml` must list it under `suiteXmlFiles`.

**From Eclipse:** right-click `testng.xml` > Run As > TestNG Suite. For headless, add `-Dheadless=true` under Run Configurations > Arguments > VM arguments.

## Results

| Output | Location |
|---|---|
| Extent HTML report | `reports/Test-Report-<timestamp>.html` |
| Execution log | `logs/automation.log` |
| TestNG reports (Eclipse runs) | `test-output/` |

Press F5 in Eclipse to see newly created files.

## Project structure

```
src/test/java
  model/       Flight, Passenger (data records)
  pageObject/  basePage, homePage, flightsPage, purchasePage, confirmationPage
  testBase/    baseClass (browser setup, test data)
  testCase/    flightBooking (tests)
  utilities/   ExtentReportManager, ReportLogger, projectPaths
src/test/resources
  config.properties, log4j2.xml
testng.xml
pom.xml
```

## Known application defect (expected failure)
`verifyAmountMatchesSelectedFare` fails, so the Maven build is red.

- The purchase page shows a fixed flight (`Your flight from TLV to SFO has been reserved.`, UA954, total 914.76) whatever was selected.
- The confirmation always shows 555 USD.

The assertion is left strict because the requirement is that the amount matches the fare. 
Changing the expected value to 555 would hide the defect. The check is a separate method, so the other validations still run and report.
