Feature: Search employees in the system

  Background:
  # Given user is able to access HRMS application
    When user enters valid username and password
    And user clicks on login button
    Then user is able to login successfully
    When user clicks on PIM option
    And user clicks on employee list option

  @sprint1 @regression
  Scenario: Search Employee by id
    When user enters valid employee id
    And use clicks on search button
    Then user is able to see the employee details

  @sprint1 @regression
  Scenario: Search Employee by name
    When user enters valid employee name
    And use clicks on search button
    Then user is able to see the employee details
