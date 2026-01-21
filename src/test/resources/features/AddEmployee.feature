Feature: Add employee in the system

  Background:
    When user enters valid username and password
    And user clicks on login button
    Then user is able to login successfully
    When user clicks on PIM option
    And user clicks on Add Employee button

  @add
  Scenario: Adding an employee normally
    When user enters firstname and middlename and lastname
    And user clicks on save button
    Then employee is added successfully

    @parameters
  Scenario: Adding an employee normally
    When user enters "steph" and "ms" and "sanchez"
    And user clicks on save button
    Then employee is added successfully

  @examples @regression
  Scenario Outline: Adding an employee using examples table
    When user enters "<firstname>" and "<middlename>" and "<lastname>" field values
    And user clicks on save button
    Then employee is added successfully
    Examples:
      | firstname | middlename | lastname |
      | Andrae    | ms         | Zalaya   |
      | Kevin     | ms         | Adams    |
      | Hamit     | ms         | ahmed    |


  @datatable @regression
  Scenario: Adding employees using data table
    When user enters firstname and middlename and lastname field values
    |firstname|middlename|lastname|
    | Andrae    | ms         | Zalaya   |
    | Kevin     | ms         | Adams    |
    | Hamit     | ms         | ahmed    |


    @excel @regression
 Scenario: Adding employees using excel file
   When user enters firstname and middlename and lastname field values using excel and verify them
