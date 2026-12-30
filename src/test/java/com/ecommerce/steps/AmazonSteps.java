package com.ecommerce.steps;

import com.ecommerce.pages.amazon.AmazonCartPage;
import com.ecommerce.pages.amazon.AmazonHomePage;
import com.ecommerce.pages.amazon.AmazonProductPage;
import com.ecommerce.pages.amazon.AmazonSearchResultsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

/** Cucumber creates a new instance per scenario, after the browser has been started in Hooks. */
public class AmazonSteps {

    private final AmazonHomePage homePage = new AmazonHomePage();
    private final AmazonSearchResultsPage resultsPage = new AmazonSearchResultsPage();
    private final AmazonProductPage productPage = new AmazonProductPage();
    private final AmazonCartPage cartPage = new AmazonCartPage();

    @Given("I am on the Amazon home page")
    public void openHomePage() {
        homePage.open();
    }

    @When("I search Amazon for {string}")
    public void search(String product) {
        homePage.search(product);
    }

    @When("I sort Amazon results by {string}")
    public void sort(String option) {
        resultsPage.sortBy(option);
    }

    @When("I open the first Amazon product")
    public void openFirstProduct() {
        resultsPage.openFirstProduct();
    }

    @Then("the Amazon home page is shown")
    public void homePageIsShown() {
        assertTrue(homePage.isOpen(), "Amazon home page is not shown");
    }

    /** "Most", because results also contain adverts for other products. */
    @Then("most Amazon results mention {string}")
    public void mostResultsMention(String keyword) {
        List<String> titles = resultsPage.getTitles();
        long matching = titles.stream().filter(t -> t.toLowerCase().contains(keyword.toLowerCase())).count();
        assertTrue(matching * 2 > titles.size(),
                "Only " + matching + " of " + titles.size() + " results mention " + keyword + ": " + titles);
    }

    @Then("the Amazon sort order is {string}")
    public void sortOrderIs(String urlValue) {
        assertTrue(resultsPage.isSortedBy(urlValue), "Results are not sorted by " + urlValue);
    }

    @Then("the Amazon product has a title and a price")
    public void productHasTitleAndPrice() {
        assertFalse(productPage.getTitle().isEmpty(), "Product title is empty");
        assertTrue(productPage.getPrice() > 0, "Product price is not above zero");
    }

    @When("I open the Amazon cart")
    public void openCart() {
        homePage.openCart();
    }

    @Then("the Amazon cart is empty")
    public void cartIsEmpty() {
        assertTrue(cartPage.isEmpty(), "Cart is not empty");
    }
}
