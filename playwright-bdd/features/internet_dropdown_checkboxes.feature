@regression
Feature: Dropdown and checkboxes on the-internet

  As a tester
  I want to interact with a dropdown and checkboxes
  So I can verify basic form controls work as expected

  @smoke
  Scenario: Select option 2 from the dropdown
    Given I open the dropdown page
    When I select option "2" from the dropdown
    Then option "2" should be selected

  Scenario: Check both checkboxes, then uncheck the first one
    Given I open the checkboxes page
    When I check both checkboxes
    And I uncheck the first checkbox
    Then the first checkbox should be unchecked
    And the second checkbox should be checked
