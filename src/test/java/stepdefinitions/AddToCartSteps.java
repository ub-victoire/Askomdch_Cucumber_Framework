
package stepdefinitions;

import domain.Product;

import io.cucumber.java.DataTableType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AddToCartSteps {

    private boolean onStorePage;
    private boolean productAvailable;
    private boolean productAdded;
    private int cartQuantity;

    // Store Product objects instead of using a Map
    private final List<Product> catalogue = new ArrayList<>();

    private String cartProductName;

    // Convert Cucumber DataTable rows into Product objects
    @DataTableType
    public Product productEntry(Map<String, String> row) {
        return new Product(
                row.get("name"),
                Integer.parseInt(row.get("price")),
                Integer.parseInt(row.get("stock"))
        );
    }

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

    @Given("the store has the following products:")
    public void storeHasFollowingProduct(List<Product> products) {

        catalogue.addAll(products);
    }

    // Find a product in the catalogue by its name
    private Product findProduct(String name) {

        return catalogue.stream()
                .filter(p -> p.getName().equals(name))
                .findFirst()
                .orElse(null);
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
    public void customerAddsSeveralUnitsToCart(int quantity) {

        assertTrue(onStorePage, "Customer must be on the store page");
        assertTrue(productAvailable, "Product must be available");

        cartQuantity += quantity;
        productAdded = true;
    }

    @When("the customer adds {string} to the cart")
    public void theCustomerAddsToTheCart(String productName) {

        assertTrue(onStorePage, "Customer must be on the store page");

        Product product = findProduct(productName);

        assertNotNull(product,
                "Product not in catalogue: " + productName);

        assertTrue(product.getStock() > 0,
                "Product must be in stock: " + productName);

        cartProductName = productName;
        cartQuantity += 1;
        productAdded = true;
        productAvailable = true;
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

    @Then("the cart should contain {int} units of the product")
    public void cartShouldContainExpectedQuantity(int expectedQuantity) {

        assertEquals(expectedQuantity, cartQuantity,
                "Cart quantity is incorrect");
    }

    @Then("the cart should contain {int} item named {string}")
    public void cartShouldContainExpectedProduct(
            int expectedQuantity, String expectedProductName) {

        assertEquals(expectedQuantity, cartQuantity,
                "Cart quantity is incorrect");

        assertEquals(expectedProductName, cartProductName,
                "Cart contains the wrong product");
    }
}
