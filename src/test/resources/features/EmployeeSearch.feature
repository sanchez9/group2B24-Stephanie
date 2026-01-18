Feature: Employee Search in HRMS
  As an HRMS administrator
  I want to search for employees by name or ID
  So that I can quickly locate and access employee records

  Background:
    Given the admin user is logged into the HRMS application
    And the admin navigates to the PIM Employee List page
    And an employee named "Ana Karenina" exists in the system
    And the system retrieves the Employee ID for "Ana Karenina"
  @employeeSearch
  Scenario: Search employees using various criteria
    When the admin searches for employees using the following data:

      |fieldType   |input       |expectedResult                                         |
      |EmployeeName|Ana Karenina|Employee record(s) matching the full name are displayed|
      |EmployeeName|Ana         |Matching employees appear in the dropdown/list         |
      |CaseInsensitive|ana karenina|Matching employees appear in dropdown/list          |
      |Employee ID    |<EMP_ID>  |Employee record with exact ID is displayed          |
      |Non-Existing Name|Nora Mars |"No Records Found" message is displayed             |
      |Non-Existing ID  |00abc00   |No Records Found" message is displayed              |
      |Empty            |          |All employees are displayed based on selected filter (Current/Past)|
      |Special Characters|@#$%ab2  |"No Records Found" message is displayed, system remains stable     |

    Then the system should display results according to the expectedResult