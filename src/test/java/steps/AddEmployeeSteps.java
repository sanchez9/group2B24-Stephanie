package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AddEmployeePages;
import utils.CommonMethods;
import utils.ExcelReader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AddEmployeeSteps extends CommonMethods {

    @When("user clicks on PIM option")
    public void user_clicks_on_pim_option() {
        //WebElement pimOption = driver.findElement(By.xpath("(//*[text()='PIM'])[1]"));
        // pimOption.click();
        click(dashboardPage.pimOption);

    }

    @When("user clicks on Add Employee button")
    public void user_clicks_on_add_employee_button() {
        //WebElement addEmpOption = driver.findElement(By.xpath("(//*[text()='Add Employee'])[1]"));
        click(dashboardPage.addEmpOption);
    }

    @When("user enters firstname and middlename and lastname")
    public void user_enters_firstname_and_middlename_and_lastname() {
        //WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
        sendText("Srikanth", addEmployeePages.firstNameLoc);

        //WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
        sendText("ms", addEmployeePages.middleNameloc);

        //WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));
        sendText("Dharmarao", addEmployeePages.lastNameloc);
    }

    @When("user clicks on save button")
    public void user_clicks_on_save_button() {
       // WebElement saveButton = driver.findElement(By.xpath("//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']"));
        click(addEmployeePage.saveButton);
    }

    @Then("employee is added successfully")
    public void employee_is_added_successfully() {
        // System.out.println("Test passed");
    }

    @When("user enters {string} and {string} and {string}")
    public void user_enters_and_and(String firstname, String middlename, String lastname) throws InterruptedException {
        Thread.sleep(1000);
        //WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
        sendText(firstname, addEmployeePages.firstNameLoc);

        Thread.sleep(1000);
        //WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
        sendText(middlename, addEmployeePages.middleNameloc);

        Thread.sleep(1000);
        //WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));
        sendText(lastname, addEmployeePages.lastNameloc);

    }

    @When("user enters {string} and {string} and {string} field values")
    public void user_enters_and_and_field_values(String firstname, String middlename, String lastname) throws InterruptedException {
        Thread.sleep(1000);
        //WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
        sendText(firstname, addEmployeePages.firstNameLoc);

        Thread.sleep(1000);
        //WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
        sendText(middlename, addEmployeePages.middleNameloc);

        Thread.sleep(1000);
        //WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));
        sendText(lastname, addEmployeePages.lastNameloc);

    }

    @When("user enters firstname and middlename and lastname field values")
    public void user_enters_firstname_and_middlename_and_lastname_field_values(io.cucumber.datatable.DataTable dataTable) throws InterruptedException, IOException {
        //key value pair is called maps

        List<Map<String, String>> employeeNames = dataTable.asMaps();
        for (Map<String, String> employee : employeeNames) {
            System.out.println(employee.get("firstname"));

            //reading the values based on the keys and fill it in the fields
            Thread.sleep(1000);
            //WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
            sendText(employee.get("firstname"), addEmployeePages.firstNameLoc);

            Thread.sleep(1000);
            //WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
            sendText(employee.get("middlename"), addEmployeePages.middleNameloc);

            Thread.sleep(1000);
            //WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));
            sendText(employee.get("lastname"), addEmployeePages.lastNameloc);

            //WebElement saveButton = driver.findElement(By.xpath("//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']"));
            click(addEmployeePage.saveButton);

            Thread.sleep(1000);
            //WebElement addEmpOption = driver.findElement(By.xpath("(//*[text()='Add Employee'])[1] "));
            click(dashboardPage.addEmpOption);
        }

        }

        @When("user enters firstname and middlename and lastname field values using excel and verify them")
        public void user_enters_firstname_and_middlename_and_lastname_field_values_using_excel_and_verify_them () throws IOException, InterruptedException {
            List<Map<String, String>> newEmployees = ExcelReader.read();
            for (Map<String, String> employee : newEmployees) {

                //reading the values based on the keys and fill it in the fields
                Thread.sleep(1000);
                //WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
                sendText(employee.get("firstName"), addEmployeePages.firstNameLoc);

                Thread.sleep(1000);
                //WebElement middleNameloc = driver.findElement(By.xpath("//*[@name='middleName']"));
                sendText(employee.get("middleName"), addEmployeePages.middleNameloc);

                Thread.sleep(1000);
                //WebElement lastNameloc = driver.findElement(By.xpath("//*[@name='lastName']"));
                sendText(employee.get("lastName"), addEmployeePages.lastNameloc);

                //WebElement saveButton = driver.findElement(By.xpath("//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']"));
                click(addEmployeePage.saveButton);

                Thread.sleep(1000);
                //WebElement addEmpOption = driver.findElement(By.xpath("(//*[text()='Add Employee'])[1] "));
                click(dashboardPage.addEmpOption);

            }

        }
    }


