@regression
Feature: OrangeHRM login

  Background:
    Given I am on the OrangeHRM login page

  @smoke
  Scenario: Valid login lands on the dashboard
    When I log in to OrangeHRM as "Admin" with password "admin123"
    Then I should see the OrangeHRM dashboard
    And the logged in username should be displayed

  Scenario: Wrong password shows an error
    When I log in to OrangeHRM as "Admin" with password "wrong_password"
    Then I should see the OrangeHRM error message "Invalid credentials"
