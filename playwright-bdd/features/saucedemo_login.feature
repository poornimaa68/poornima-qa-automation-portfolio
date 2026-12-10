@regression
Feature: SauceDemo login

  As a shopper
  I want to log in to SauceDemo
  So I can browse and buy products

  Background:
    Given I open the SauceDemo login page

  @smoke
  Scenario: Log in with valid credentials
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should see the inventory page

  Scenario: Locked-out user sees an error
    When I log in with username "locked_out_user" and password "secret_sauce"
    Then I should see the error message "Epic sadface: Sorry, this user has been locked out."

  Scenario: Wrong password shows an error
    When I log in with username "standard_user" and password "wrong_password"
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"
