# EcommerceAutomation

UI test automation for Amazon.in, Flipkart and Booking.com.

**Stack:** Java 17, Selenium 4, Cucumber (BDD), TestNG, Maven, Page Object Model, Extent Reports.

## What is tested

| Site | Scenarios |
|---|---|
| Amazon.in | Home page, search (2 products), sort by price, product page, empty cart |
| Flipkart | Home page, search (2 products), sort by price, product page |
| Booking.com | Search form, search by city and dates (2 cities), review score filter, open a hotel |

No scenario logs in, places an order or makes a booking.

## Run

Needs Chrome. If Java or Maven is not installed, `run-tests.cmd` uses the copies bundled with IntelliJ IDEA.

```powershell
.\run-tests.cmd                                             # everything
.\run-tests.cmd "-Dcucumber.filter.tags=@flipkart"          # one site: @amazon, @flipkart or @booking
.\run-tests.cmd "-Dcucumber.filter.tags=@smoke"             # quick check
.\run-tests.cmd "-Dbrowser=edge" "-Dheadless=true"          # another browser, no window
```

Settings are in `src/main/resources/config.properties`. The number of browsers running at once is
`data-provider-thread-count` in `testng.xml`.

Reports: `reports/ExtentReport.html` and `reports/cucumber-report.html`. A failed scenario includes a screenshot.

## Structure

```
src/main/java/com/ecommerce
  config/   Config          reads config.properties, -Dkey=value wins
  driver/   DriverFactory   one browser per scenario (ThreadLocal)
  pages/    BasePage        shared waits and actions
            BotCheck        skips a scenario when a site shows a CAPTCHA
            amazon/ flipkart/ booking/   page objects
src/test/java/com/ecommerce
  hooks/    start and close the browser, screenshot on failure
  runner/   Cucumber + TestNG runner
  steps/    step definitions, one class per site
src/test/resources/features   one feature file per site
```

## Known limits

- These are live sites. A page redesign can break locators.
- The sites may refuse automated browsers. The framework does not bypass this: the scenario is reported as
  **skipped**, with the reason. Booking.com currently redirects Selenium from the search results to a city page,
  so its search scenarios are skipped.
- The Amazon scenarios have not been run yet; their locators still need checking against the live site.
- Check each site's terms before running often, and keep the number of parallel browsers low.
