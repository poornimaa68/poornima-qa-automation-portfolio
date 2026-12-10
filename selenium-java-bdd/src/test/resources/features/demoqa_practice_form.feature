@regression
Feature: DemoQA practice form

  @smoke
  Scenario: Fill and submit the practice form
    Given I am on the practice form page
    When I fill in the practice form
      | firstName | Poornima           |
      | lastName  | Kanagaraj          |
      | email     | poornima@test.com  |
      | gender    | Female             |
      | mobile    | 9876543210         |
    And I submit the practice form
    Then the confirmation modal title should be "Thanks for submitting the form"
