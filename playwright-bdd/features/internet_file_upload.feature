@regression
Feature: File upload on the-internet

  As a tester
  I want to upload a file
  So I can verify the site accepts and shows it

  @smoke
  Scenario: Upload a text file and verify its name is shown
    Given I open the file upload page
    When I upload the file "test-data/sample.txt"
    Then the uploaded file name "sample.txt" should be displayed
