@regression
Feature: SauceDemo checkout

  As a logged-in shopper
  I want to add items to my cart and check out
  So I can complete a purchase

  Background:
    Given I am logged in to SauceDemo as "standard_user"

  @smoke
  Scenario: Add two items and complete checkout end to end
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Bike Light" to the cart
    And I open the cart
    Then the cart should contain 2 items
    When I proceed to checkout
    And I fill in the checkout details with first name "John", last name "Doe" and postal code "12345"
    And I finish the checkout
    Then I should see the order confirmation "Thank you for your order!"

  Scenario: Sort products by price, lowest first
    When I sort the products by "Price (low to high)"
    Then the products should be sorted from lowest to highest price
