package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.DependentsPage;
import utils.CommonMethods;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class DependentSteps extends CommonMethods {


    @When("user clicks on My Info option")
    public void user_clicks_on_my_info_option() throws InterruptedException {
        click(myInfoPage.MyInfoOption);
    }

    @When("user clicks on Dependents options")
    public void user_clicks_on_dependents_options() throws InterruptedException {
        click(myInfoPage.dependentsOption);
    }

    @Then("user can see Assigned Dependent text")
    public void user_can_see_assigned_dependent_text() throws InterruptedException {
        Assert.assertTrue(myInfoPage.myInfoTxt.isDisplayed());
        System.out.println("Icon Present, Test Passed");
    }

    @When("user adds dependents with valid data")
    public void user_adds_dependents_with_valid_data(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
        List<Map<String, String>> dependentsTable = dataTable.asMaps();
        for (Map<String, String> dependentsRows : dependentsTable) {

            click(dependentsPage.addButton);


            sendText(dependentsRows.get("name"), dependentsPage.nameField);

            selectFromCustomDropdown(
                    dependentsPage.relationshipDropdown,
                    dependentsPage.relationshipOptions,
                    dependentsRows.get("relationship")
            );

            if (dependentsRows.get("relationship").equalsIgnoreCase("other")
                    && dependentsRows.containsKey("specification")) {
                sendText(
                        dependentsRows.get("specification"),
                        dependentsPage.PleaseSpecifyField
                );
            }
            sendText(dependentsRows.get("dob"), dependentsPage.dateOfBirthInput);

            click(dependentsPage.SaveButton);

            waitForVisibility(dependentsPage.SuccessMessage);
            waitForInvisibility(dependentsPage.SuccessMessage);


        }
    }

    @Then("dependent is saved successfully")
    public void dependent_is_saved_successfully() {
        //Intentionally left blank
    }

    @When("user adds dependents with invalid data")
    public void user_adds_dependents_with_invalid_data(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
        List<Map<String, String>> dependentsTableInvalid = dataTable.asMaps();
        boolean validationSeen = false;

        for (Map<String, String> dependentsRows2 : dependentsTableInvalid) {

            //Open add dependent form
            click(dependentsPage.addButton);


            //fill name
            sendText(dependentsRows2.get("name"), dependentsPage.nameField);

            //select relationship
            selectFromCustomDropdown(
                    dependentsPage.relationshipDropdown,
                    dependentsPage.relationshipOptions,
                    dependentsRows2.get("relationship")
            );

            //Enter specification only if relationship = other

            if ("other".equalsIgnoreCase(dependentsRows2.get("relationship"))
                    && dependentsRows2.get("specification") != null) {
                sendText(
                        dependentsRows2.get("specification"),
                        dependentsPage.PleaseSpecifyField);
            }
            //fill DOB
            sendText(dependentsRows2.get("dob"), dependentsPage.dateOfBirthInput);
            click(dependentsPage.SaveButton);


            boolean hasValidation = dependentsPage.validationMessages.size()>0;

            boolean saved = isElementDisplayed(dependentsPage.SuccessMessage);

            if (hasValidation) {
                validationSeen = true;

                if (isElementDisplayed(dependentsPage.CancelButton)) {
                    click(dependentsPage.CancelButton);
                }
                waitForVisibility(dependentsPage.addButton);


            } else if (saved) {
                System.out.println("WARNING: Invalid data accepted: " + dependentsRows2);

                //cleanup
                click(dependentsPage.deleteButton);
                click(dependentsPage.ConfirmDeleteBtn);

            }
        }
        Assert.assertTrue(
                "No validation errors were triggered by any invalid dataset",
                validationSeen

        );
    }




    @Then("validation error messages should appear")
    public void validation_error_messages_should_appear() {
        //INTENTIONALLY LEFT EMPTY
    }


    @When("user edits dependents child information using excel and verifies them")
    public void user_edits_dependents_child_information_using_excel_and_verifies_them() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();

    }

    @When("user edits dependents other information using excel and verifies them")
    public void user_edits_dependents_other_information_using_excel_and_verifies_them() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();

    }

    @When("user clicks delete icon")
    public void user_clicks_delete_icon() {
        click(dependentsPage.deleteButton);

    }

    @When("user clicks the confirm delete button")
    public void user_clicks_the_confirm_delete_button() {
        click(dependentsPage.ConfirmDeleteBtn);


    }

    @Then("user receives successfully deleted message")
    public void user_receives_successfully_deleted_message() {
        waitForVisibility(dependentsPage.SuccessDeleteToast);
        Assert.assertTrue(dependentsPage.SuccessDeleteToast.isDisplayed());
    }

    @When("user clicks on select all checkbox")
    public void user_clicks_on_select_all_checkbox() {
        click(dependentsPage.CheckBoxSelectAll);
    }

    @When("user clicks on delete selected button")
    public void user_clicks_on_delete_selected_button() {
        click(dependentsPage.DeleteSelectedBtn);
    }

}