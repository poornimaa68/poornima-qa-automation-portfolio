@regression
Feature: Dynamic loading on the-internet

  As a tester
  I want to wait for content that loads after a delay
  So I can verify the page handles slow loading correctly

  @smoke
  Scenario: Example 1 — hidden element appears after loading
    Given I open the dynamic loading example 1 page
    When I click the Start button
    Then "Hello World!" should appear

  Scenario: Example 2 — element renders after loading
    Given I open the dynamic loading example 2 page
    When I click the Start button
    Then "Hello World!" should appear
