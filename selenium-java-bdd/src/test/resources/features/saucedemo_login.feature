@regression
Feature: SauceDemo login

  Background:
    Given I am on the SauceDemo login page

  @smoke
  Scenario: Valid login with standard user
    When I log in as "standard_user" with password "secret_sauce"
    Then I should see the inventory page

  Scenario: Locked out user sees an error
    When I log in as "locked_out_user" with password "secret_sauce"
    Then I should see the error message "Epic sadface: Sorry, this user has been locked out."

  Scenario: Wrong password shows an error
    When I log in as "standard_user" with password "wrong_password"
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"
