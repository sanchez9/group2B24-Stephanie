Feature: User Story 12345 - Login related scenarios

  Background:
   # Given user is able to access HRMS application

  @login @stephanie @sprint1 @smoke
  Scenario: Valid Admin Login
    When user enters valid username and password
    And user clicks on login button
    Then user is able to login successfully


  @invalid @sprint2 @regression
  Scenario: Invalid admin login
    When user enters invalid username and password
    And user clicks on login button
    Then user is able to see error message


