package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;
import utils.CommonMethods;

import java.io.IOException;
import java.util.List;
import java.util.Map;


public class EmployeeSearch extends CommonMethods {

    @Given("the admin user is logged into the HRMS application")
    public void the_admin_user_is_logged_into_the_hrms_application() throws IOException {
        login();
    }

    @Given("the admin navigates to the PIM Employee List page")
    public void the_admin_navigates_to_the_pim_employee_list_page() {
        click(dashboardPage.pimOption);
        click(employeeSearchPage.empList);
        waitForElementToBeVisible(employeeSearchPage.searchButton);
    }

    @Given("an employee named {string} exists in the system")
    public void an_employee_named_exists_in_the_system(String fullName) {

        // Make sure we are on Employee List page and fields are clean
        clear(employeeSearchPage.empNameSearchField);
        clear(employeeSearchPage.empIdSearchField);
        // Search by full name
        searchEmployeeByName(fullName);

        // If not found -> create employee then capture generated ID
        if (isNoRecordsFoundSafe()) {
            // using method to add employee from provided full name
            createEmployeeFromFullName(fullName);
            // Capture ID from Personal Details page (input value)
            waitForElementToBeVisible(addEmployeePage.createdID);
            String createdId = addEmployeePage.createdID.getAttribute("value");
            saveEmployee(fullName, createdId);
            // Go back to Employee List
            click(dashboardPage.pimOption);
            click(employeeSearchPage.empList);
            waitForElementToBeVisible(employeeSearchPage.searchButton);

        } else {
            // Found -> capture ID from results table (cell text)
            // employeeSearchPage.getID should be the ID cell in first row
            waitForElementToBeVisible(employeeSearchPage.getID);
            String existingId = employeeSearchPage.getID.getText().trim();
            saveEmployee(fullName, existingId);
        }
    }

    @When("the admin searches for employees using the following data:")
    public void the_admin_searches_for_employees_using_the_following_data(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {

        List<Map<String, String>> rows = dataTable.asMaps();

        for (Map<String, String> row : rows) {

            String fieldType = row.get("fieldType").trim();
            String input = row.get("input") == null ? "" : row.get("input").trim();
            String expectedResult = row.get("expectedResult").trim().toLowerCase();

            if ("SAVED_ID".equalsIgnoreCase(input)) {
                input = getSavedEmpId();
            }

            // ALWAYS reset first (prevents leftover data causing fails)
            click(employeeSearchPage.resetButton);
            waitForElementToBeVisible(employeeSearchPage.empNameSearchField);
            waitForElementToBeVisible(employeeSearchPage.empIdSearchField);

            // ---- Perform search based on field type ----
            // Normalize fieldType
            String ft = fieldType.trim();

            if (ft.equalsIgnoreCase("EmployeeName")
                    || ft.equalsIgnoreCase("CaseInsensitive")
                    || ft.equalsIgnoreCase("Non-Existing Name")
                    || ft.equalsIgnoreCase("Special Characters")) {

                searchEmployeeByName(input);

            }  else if (ft.equalsIgnoreCase("Employee ID")
                    || ft.equalsIgnoreCase("Non-Existing ID")) {

                clear(employeeSearchPage.empIdSearchField);
                sendText(employeeSearchPage.empIdSearchField, input); // FIXED
                click(employeeSearchPage.searchButton);
                waitForSearchToFinish();

            } else if (ft.equalsIgnoreCase("Empty")) {
                // leave empty, but still click search
                click(employeeSearchPage.searchButton);
                waitForSearchToFinish();

            } else {
                throw new RuntimeException("Unknown fieldType: [" + fieldType + "]");
            }

            // ---- Validate results based on expectedResult text ----
            if (expectedResult.contains("no records found")) {
                validateNoRecordsFound();
            } else if (expectedResult.contains("exact id")) {
                validateExactEmployeeIdDisplayed(input);
            } else {
                validateMatchingResultsDisplayed();
            }
        }
    }

    @Then("the system should display results according to the expectedResult")
    public void the_system_should_display_results_according_to_the_expected_result() {
        // Validation is performed per row in the
    }

    //helper method
    private boolean isNoRecordsFoundSafe() {
        try {
            return employeeSearchPage.noRecFound.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public void validateMatchingResultsDisplayed() {
        // If "No Records Found" is visible, then it's not matching results
        if (isNoRecordsFoundSafe()) {
            throw new AssertionError("Expected matching results, but 'No Records Found' was displayed.");
        }
        // Otherwise expect at least one result row (use what you already have: getID)
        waitForElementToBeVisible(employeeSearchPage.getID);
    }

}


