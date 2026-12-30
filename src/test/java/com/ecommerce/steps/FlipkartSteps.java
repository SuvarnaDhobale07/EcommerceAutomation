package com.ecommerce.steps;

import com.ecommerce.pages.flipkart.FlipkartHomePage;
import com.ecommerce.pages.flipkart.FlipkartProductPage;
import com.ecommerce.pages.flipkart.FlipkartSearchResultsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

/** Cucumber creates a new instance per scenario, after the browser has been started in Hooks. */
public class FlipkartSteps {

    private final FlipkartHomePage homePage = new FlipkartHomePage();
    private final FlipkartSearchResultsPage resultsPage = new FlipkartSearchResultsPage();
    private final FlipkartProductPage productPage = new FlipkartProductPage();

    @Given("I am on the Flipkart home page")
    public void openHomePage() {
        homePage.open();
    }

    @When("I search Flipkart for {string}")
    public void search(String product) {
        homePage.search(product);
    }

    @When("I sort Flipkart results by {string}")
    public void sort(String option) {
        resultsPage.sortBy(option);
    }

    @When("I open the first Flipkart product")
    public void openFirstProduct() {
        resultsPage.openFirstProduct();
    }

    @Then("the Flipkart home page is shown")
    public void homePageIsShown() {
        assertTrue(homePage.isOpen(), "Flipkart home page is not shown");
    }

    /** "Most", because results also contain adverts for other products. */
    @Then("most Flipkart results mention {string}")
    public void mostResultsMention(String keyword) {
        List<String> titles = resultsPage.getTitles();
        long matching = titles.stream().filter(t -> t.toLowerCase().contains(keyword.toLowerCase())).count();
        assertTrue(matching * 2 > titles.size(),
                "Only " + matching + " of " + titles.size() + " results mention " + keyword + ": " + titles);
    }

    @Then("the Flipkart sort order is {string}")
    public void sortOrderIs(String urlValue) {
        assertTrue(resultsPage.isSortedBy(urlValue), "Results are not sorted by " + urlValue);
    }

    @Then("the Flipkart product has a title and a price")
    public void productHasTitleAndPrice() {
        assertFalse(productPage.getTitle().isEmpty(), "Product title is empty");
        assertTrue(productPage.getPrice() > 0, "Product price is not above zero");
    }
}
