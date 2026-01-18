package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.CommonMethods;

import java.io.IOException;
import java.util.List;
import java.util.Map;


public class EmployeeSearch extends CommonMethods {
    public static String employeeID;
    public static String employeeName;
    public static String expectedResult;
    @Given("the admin user is logged into the HRMS application")
    public void the_admin_user_is_logged_into_the_hrms_application() throws IOException {
        login();
    }
    @Given("the admin navigates to the PIM Employee List page")
    public void the_admin_navigates_to_the_pim_employee_list_page() {
        click(dashboardPage.pimOption);
        click(employeeSearchPage.empList);
    }
    @Given("an employee named {string} exists in the system")
    public void an_employee_named_exists_in_the_system(String name) {
        employeeName=name;
        //search if employee exists in the system
        sendText(name, employeeSearchPage.empNameSearchField);
        click(employeeSearchPage.searchButton);

        if(isDisplayed(employeeSearchPage.noRecFound)){
            //employee doesn't exist-create an employee
            click(addEmployeePage.addEmployee);
            String firstName=name.split(" ")[0];
            String lastName=name.split(" ")[1];
            sendText(firstName, addEmployeePage.firstName);
            sendText(lastName, addEmployeePage.lastName);
            click(addEmployeePage.saveButton);
            isDisplayed(addEmployeePage.persDetails);
        }
    }
    @Given("the system retrieves the Employee ID for {string}")
    public void the_system_retrieves_the_employee_id_for(String name) {
        click(employeeSearchPage.empList);
        sendText(name, employeeSearchPage.empNameSearchField);
        click(employeeSearchPage.searchButton);
        waitForElementToBeVisible(employeeSearchPage.getID);
        employeeID=employeeSearchPage.getID.getText();
    }

    @When("the admin searches for employees using the following data:")
    public void the_admin_searches_for_employees_using_the_following_data(io.cucumber.datatable.DataTable dataTable) {

        List<Map<String, String>> searchData = dataTable.asMaps();
        for (Map<String, String> row : searchData) {

            String fieldType = row.get("fieldType");
            String input = row.get("input");
            expectedResult = row.get("expectedResult");

            switch (fieldType) {
                case "EmployeeName":
                case "CaseInsensitive":
                    sendText(input,employeeSearchPage.empNameSearchField);
                    break;
                case "Employee ID":
                    if (input.equals("<EMP_ID>")) {
                        sendText(employeeID,employeeSearchPage.empIdSearchField);
                    } else {
                        sendText(input,employeeSearchPage.empIdSearchField);
                    }
                    break;

                case "Non-Existing Name":
                    sendText(input,employeeSearchPage.empNameSearchField);
                    break;

                case "Non-Existing ID":
                    sendText(input,employeeSearchPage.empIdSearchField);
                    break;

                case "Empty":
                    // leave fields empty intentionally
                    break;

                case "Special Characters":
                    sendText(input,employeeSearchPage.empIdSearchField);
                    break;
            }

            click(employeeSearchPage.searchButton);

        }
    }

    @Then("the system should display results according to the expectedResult")
    public void the_system_should_display_results_according_to_the_expected_result() {

        if (expectedResult.contains("No Records Found")) {
            isDisplayed(employeeSearchPage.noRecFound);

        } else {
           // isDisplayed()
           // assertTrue(employeeList.searchResultsTable.isDisplayed());
        }
    }
    }

