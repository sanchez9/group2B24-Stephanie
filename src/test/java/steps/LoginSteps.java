package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.CommonMethods;
import utils.ConfigReader;

import java.io.IOException;

public class LoginSteps extends CommonMethods {


    @Given("user is able to access HRMS application")
    public void user_is_able_to_access_hrms_application()  {
        openBrowserAndLaunchApplication();

    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
       // WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        //WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));
        sendText(ConfigReader.read("userName"), loginPage.usernameField);
        sendText(ConfigReader.read("password"), loginPage.passwordField);


    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        WebElement loginButton = driver.findElement(By.xpath("//*[@type='submit']"));
        click(loginPage.loginButton);
    }

    @Then("user is able to login successfully")
    public void user_is_able_to_login_successfully() {
        Assert.assertTrue(dashboardPage.dashboardTxt.isDisplayed());
        System.out.println("Test passed");
    }

    @When("user enters invalid username and password")
    public void user_enters_invalid_username_and_password() {
        //WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        //WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));
        sendText("hrm_user123", loginPage.usernameField);
        sendText("hrm_user@123", loginPage.passwordField);
    }
    @Then("user is able to see error message")
    public void user_is_able_to_see_error_message() {
        //WebElement invalidMessage= driver.findElement(By.xpath("//*[@class='class='oxd-alert-content oxd-alert-content--error']"));
        String expectedErrorMessage = loginPage.errorMessageLoc.getText();
        Assert.assertEquals("Invalid", expectedErrorMessage);
        System.out.println("error message displayed");


    }

}
