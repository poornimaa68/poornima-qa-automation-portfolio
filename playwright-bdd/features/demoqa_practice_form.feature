@regression
Feature: DemoQA automation practice form

  As a user
  I want to fill in and submit the practice form
  So I can confirm my details are accepted

  @smoke
  Scenario: Fill in the form and submit it
    Given I open the practice form page
    When I fill in the practice form
    And I submit the form
    Then the confirmation modal should be visible
    And the modal should show "Thanks for submitting the form"
