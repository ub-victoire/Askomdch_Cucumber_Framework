package stepdefinitions;

import io.cucumber.java.en.Given;

public class AddToCartSteps {
    private boolean onStorePage;
    private boolean productAvailable;
    private boolean productAdded;
    private int cartQuantity;


    @Given("the customer is on the AskOmDch store page")
    public void customerIsOnStorePage(){
        onStorePage = true;
        productAvailable = false;
        productAdded = false;
        cartQuantity = 0;
    }

    @Given("the product is available in stock")
    public void productIsAvailableInStock(){
        productAvailable = true;
    }

    @Given("the product is out of stock")
    public void productIsOutOfStock(){
        productAvailable = false;
    }
}

