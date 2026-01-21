Feature: Add employee in the system

  Background:
    When user enters valid username and password
    And user clicks on login button
    Then user is able to login successfully
    When user clicks on PIM option
    And user clicks on Add Employee button


  Scenario: Adding an employee normally
    When user enters firstname and middlename and lastname
    And user clicks on save button
    Then employee is added successfully


  Scenario: Adding an employee normally
    When user enters "Srikanth" and "ms" and "Dharmarao"
    And user clicks on save button
    Then employee is added successfully


  Scenario Outline: Adding an employee using examples table
    When user enters "<firstname>" and "<middlename>" and "<lastname>" field values
    And user clicks on save button
    Then employee is added successfully
    Examples:
      | firstname | middlename | lastname |
      | Stephanie | ms         | Sanchez  |
      | Ivana     | Milanovic  | Miami    |
      | Ana       | ms         | Mak      |


  Scenario: Adding employees using data table
    When user enters firstname and middlename and lastname field values
      | firstname | middlename | lastname |
      | Andrae    | ms         | Zalaya   |
      | Kevin     | ms         | Adams    |
      | Hamit     | ms         | ahmed    |


  @excel @regression
  Scenario: Adding employees using excel file
    When user enters firstname and middlename and lastname field values using excel and verify them
