@regression
Feature: SauceDemo cart and checkout

  Background:
    Given I am logged in to SauceDemo as "standard_user"

  @smoke
  Scenario: Add two items to the cart and complete checkout
    When I add "Sauce Labs Backpack" and "Sauce Labs Bike Light" to the cart
    Then the cart badge should show 2
    When I open the cart
    Then the cart should contain "Sauce Labs Backpack" and "Sauce Labs Bike Light"
    When I proceed to checkout
    And I fill in the checkout details
      | firstName | Poornima |
      | lastName  | Kanagaraj |
      | zip       | 06067    |
    And I finish the checkout
    Then I should see the order confirmation "Thank you for your order!"

  Scenario: Sort products by price low to high
    When I sort products by "Price (low to high)"
    Then the first product should be "Sauce Labs Onesie"
