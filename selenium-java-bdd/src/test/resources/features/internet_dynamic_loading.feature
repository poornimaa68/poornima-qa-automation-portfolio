@regression
Feature: Dynamic loading on The Internet

  Background:
    Given I am on the dynamic loading page

  @smoke
  Scenario: Example 1 - hidden element appears after loading
    When I open dynamic loading example 1
    And I click Start
    Then I should see the text "Hello World!" after loading

  Scenario: Example 2 - element renders after loading
    When I open dynamic loading example 2
    And I click Start
    Then I should see the text "Hello World!" once it renders
