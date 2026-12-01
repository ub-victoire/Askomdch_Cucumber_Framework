@cart
Feature: Add product to cart

  As a customer
  I want to add products to my cart
  So that I can purchase them later

  Background:
    Given the customer is on the AskOmDch store page

  Rule: Only available products can be added to the cart

    Scenario: Add an available product
      Given the product is available in stock
      When the customer adds the product to the cart
      Then the product should appear in the shopping cart

    @negative
    Scenario: Attempt to add an unavailable product
      Given the product is out of stock
      When the customer adds the product to the cart
      Then the product should not be added to the cart
    Scenario: Temporary undefined step
      Given the customer views the wishlist