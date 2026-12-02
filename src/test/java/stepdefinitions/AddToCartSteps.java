
package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class AddToCartSteps {

    private boolean onStorePage;
    private boolean productAvailable;
    private boolean productAdded;
    private int cartQuantity;
    private Map<String, Integer> productStock = new HashMap<>();
    private String cartProductName;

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

    @Given ("the store has the following products:")
    public void storeHasFollowingProducts(DataTable dataTable){
        for (Map<String, String> row : dataTable.asMaps()){
            String name = row.get("name");
            int stock = Integer.parseInt(row.get("stock"));

            productStock.put(name, stock);
        }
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

    @When("the customer adds {int} units of the product to the cart")
    public void customerAddsSeveralUnitsToCart(int quantity){
        assertTrue(onStorePage, "Customer must be on the store page");

        assertTrue(productAvailable, "Production must be available");

        cartQuantity += quantity;
        productAdded = true;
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

    @Then ("the cart should contain {int} units of the product")
    public void cartShouldContainExpectedQuantity(int expectedQuantity){
        assertEquals(expectedQuantity, cartQuantity, "Cart quantity is incorrect");
    }
}
