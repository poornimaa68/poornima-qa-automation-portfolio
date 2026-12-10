@regression
Feature: File upload on The Internet

  @smoke
  Scenario: Upload a sample text file
    Given I am on the file upload page
    When I upload the file "src/test/resources/upload/sample.txt"
    Then the uploaded file name should be "sample.txt"
