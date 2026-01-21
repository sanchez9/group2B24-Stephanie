Feature: Manage dependents in employee profile

  Background:
    When user enters valid username and password
    And user clicks on login button
    Then user is able to login successfully
    When user clicks on My Info option
    And user clicks on Dependents options
    Then user can see Assigned Dependent text

  @sprint1
  Scenario: Adding a dependent for child
    When user adds dependents with valid data

      | name                       | relationship | dob        |
      | John Doe                   | Child        | 1990-03-09 |
      | Mary Jane                  | Child        | 1989-04-15 |
      | Duolingo                   | Child        | 2002-07-09 |
      | Esteban Dominguez Portillo | Child        | 1965-06-15 |
      | Jayden Daniels             | Child        | 1987-09-09 |
      | Beyonce Knowles            | Child        | 1981-09-04 |
    Then dependent is saved successfully

  @sprint1
  Scenario: Adding a dependent for child with invalid input
    When user adds dependents with invalid data

      | name                         | relationship | dob        |
      | J0hn D03                     | Child        | 1998-03-09 |
      | M@ry J@ne                    | Child        | 2002-02-28 |
      | Duolingo                     | Child        | 1702-07-09 |
      | Est3ban Domingue^ & P0rti110 | Child        | 1965-06-15 |
      | Jayden Williams              | Child        | 2300-09-09 |
      | Beyonce Knowles              | Child        | 2028-09-04 |
      | Stacy's Mom                  | Child        | 2o26-09-04 |
      | Jacob Elordi                 | Child        | 2008-99-01 |
      | DMX                          | Child        | 2009-02-30 |
    Then validation error messages should appear

  @sprint1
  Scenario: Adding a dependent for other
    When user adds dependents with valid data

      | name                       | relationship | specification | dob        |
      | John Doe                   | other        | Cousin        | 1990-03-09 |
      | Mary Jane                  | other        | Sister        | 1989-04-15 |
      | Duolingo                   | other        | Friend        | 2002-07-09 |
      | Esteban Dominguez Portillo | other        | Grandchild    | 2010-06-15 |
      | Jayden Daniels             | other        | Uncle         | 1987-09-09 |
      | Beyonce Knowles            | other        | Nephew        | 1981-09-04 |
    Then dependent is saved successfully


  @sprint1
  Scenario: Adding a dependent for other with invalid input
    When user adds dependents with invalid data
      | name                       | relationship | specification | dob         |
      | JOhn Doe                   | other        | C0us!!n       | 1998-12-31  |
      | Mary Jane                  | other        | Sister        | 2002-02-29  |
      | Duolingo                   | other        | Friend        | 17022-07-09 |
      | Esteban Dominguez Portillo | other        | Grandchild    | 1965-06-155 |
      | Jayden Daniels             | other        | Uncle         | 23oo-12-31  |
      | Beyonce Knowles            | other        | Nephew        | 2028-09-04  |
      | Mrs. Mary Jones            | other        | Aunt          | !965-03-15  |
      | Jacob Elordi               | other        | " "           | 1999-08-30  |
      | M@r1lyn &&^% M0nroe        | other        | great aunt    | 1905-02-15  |
      | Juni0r R0driguez           | other        | son           | 2005-06-05  |
    Then validation error messages should appear


  Scenario: Edit dependents
    When user edits dependents child information using excel and verifies them


  Scenario: Edit dependents for other using excel file
    When user edits dependents other information using excel and verifies them


  @sprint1
  Scenario: Delete single dependent
    When user clicks delete icon
    And user clicks the confirm delete button
    Then user receives successfully deleted message

  @sprint1
  Scenario: Delete all added dependents
    When user clicks on select all checkbox
    And user clicks on delete selected button
    And user clicks the confirm delete button
    Then user receives successfully deleted message
