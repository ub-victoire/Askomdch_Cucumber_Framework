
package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class AddToCartSteps {

    private boolean onStorePage;
    private boolean productAvailable;
    private boolean productAdded;
    private int cartQuantity;

    @Given("the customer is on the AskOmDch store page")
    public void customerIsOnStorePage() {

        onStorePage = true;
        productAvailable = false;
        productAdded = false;
        cartQuantity = 0;
    }

    @Given("the product is available in stock")
    public void productIsAvailableInStock() {

        productAvailable = true;
    }

    @Given("the product is out of stock")
    public void productIsOutOfStock() {

        productAvailable = false;
    }

    @When("the customer adds the product to the cart")
    public void customerAddsProductToCart() {

        assertTrue(onStorePage,
                "Customer must be on the store page");

        if (productAvailable) {
            productAdded = true;
            cartQuantity++;
        }
    }

    @When("the customer tries to add the product")
    public void customerTriesToAddProduct() {

        assertTrue(onStorePage,
                "Customer must be on the store page");

        if (productAvailable) {
            productAdded = true;
            cartQuantity++;
        }
    }

    @Then("the product should appear in the shopping cart")
    public void productShouldAppearInCart() {

        assertTrue(productAdded,
                "Product was not added to the cart");

        assertEquals(1, cartQuantity,
                "Cart should contain one product");
    }

    @Then("the product should not be added to the cart")
    public void productShouldNotBeAddedToCart() {

        assertFalse(productAdded,
                "Unavailable product should not be added");

        assertEquals(0, cartQuantity,
                "Cart should remain empty");
    }
}
