@ui
Feature: AskOmDch home page


    @smoke
    Scenario: The home page opens in a browser
        Given the customer opens the AskOmDch home page
        Then the page tile should contain "AskOmDch"