
package stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.HomePage;
import pages.CartPage;

public class HomePageSteps {

    private HomePage homePage = new HomePage();
    private CartPage cartPage = new CartPage();

    @Given("the customer opens the AskOmDch home page")
    public void customerOpensHomePage() {
        homePage.open();
    }

    @Then("the page title should contain {string}")
    public void pageTitleShouldContain(String expectedText) {
        String title = homePage.getTitle();
        assertTrue(title.contains(expectedText), "Title was: " + title);
    }

    @When("the customer clicks {string}")
    public void customerClicks(String linkText) {
        homePage.clickLink(linkText);
    }

    @Then("the store page should open")
    public void storePageShouldOpen() {
        String url = homePage.getCurrentUrl();
        assertTrue(url.contains("/store"), "URL was: " + url);
    }

    @Then("the page should show {int} links with the text {string}")
    public void pageShouldShowLinks(int expectedCount, String linkText) {
        int actualCount = homePage.countLinks(linkText);
        assertEquals(expectedCount, actualCount,
                "Links found with text: " + linkText);
    }

    @When("the customer adds {string} from the home page")
    public void customerAddsFromHomePage(String productName) {
        homePage.addToCart(productName);
    }

    @When("the customer opens the cart")
    public void customerOpensCart() {
        cartPage.open();
    }

    @Then("the cart page should show {string}")
    public void cartPageShouldShow(String productName) {
        assertTrue(cartPage.containsProduct(productName),
                "Product not found in cart: " + productName);
    }
}
