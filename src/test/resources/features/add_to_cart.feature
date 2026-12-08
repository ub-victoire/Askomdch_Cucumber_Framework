@cart
Feature: Add product to cart

  As a customer
  I want to add products to my cart
  So that I can purchase them later

  Background:
    Given the customer is on the AskOmDch store page

  Rule: Only available products can be added to the cart

    @smoke
    Scenario: Add an available product
      Given the product is available in stock
      When the customer adds the product to the cart
      Then the product should appear in the shopping cart

    @negative @regression
    Scenario: Attempt to add an unavailable product
      Given the product is out of stock
      When the customer adds the product to the cart
      Then the product should not be added to the cart

  @wip
  Scenario: Add several units of an available product
    Given the product is available in stock
    When the customer adds <quantity> units of the product to the cart
    Then the cart should contain <quantity> units of the product

    @smoke
    Examples:
      |quantity |
      |1        |
    @regression
    Examples:
      |quantity |
      |2        |
      |5        |

  Scenario: Add a product from the catalogue
  Given the store has the following products:
    | name   | price | stock |
    | Laptop | 999   | 5     |
    | Mouse  | 25    | 0     |
  When the customer adds "Laptop" to the cart
  Then the cart should contain 1 item named "Laptop"