@ui
Feature: AskOmDch home page


    @smoke
    Scenario: The home page opens in a browser
        Given the customer opens the AskOmDch home page
        Then the page title should contain "AskOmDch"

    @smoke
    Scenario: The customer opens the store from the home page

        Given the customer opens the AskOmDch home page
        When the customer clicks "Shop Now"
        Then the store page should open

    @smoke
    Scenario: The hope page shows the Shop Now links
        Given the customer opens the AskOmDch home page
        Then the page should show 3 links with the text "Shop Now"

    @smoke
    Scenario: The customer adds a product from the home page to the cart
        Given the customer opens the AskOmDch home page
        When the customer adds "Blue Shoes" from the home page
        And the customer opens the cart
        Then the cart page should show "Blue Shoes"

