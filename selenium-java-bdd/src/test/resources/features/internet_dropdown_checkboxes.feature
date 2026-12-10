@regression
Feature: Dropdown and checkboxes on The Internet

  @smoke
  Scenario: Select option 2 from the dropdown
    Given I am on the dropdown page
    When I select option "2" from the dropdown
    Then the selected option should be "Option 2"

  Scenario: Check both checkboxes then uncheck the first
    Given I am on the checkboxes page
    When I check both checkboxes
    Then checkbox 1 should be checked
    And checkbox 2 should be checked
    When I uncheck the first checkbox
    Then checkbox 1 should not be checked
    And checkbox 2 should be checked
