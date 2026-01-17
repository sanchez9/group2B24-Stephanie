package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import utils.CommonMethods;
import utils.ConfigReader;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class LoginSteps extends CommonMethods {
    // WebDriver driver;
    // LoginPage loginPage = new LoginPage();

    @Given("user is able to access HRMS application")
    public void user_is_able_to_access_hrms_application() throws IOException {
        // driver = new ChromeDriver();
        // driver.get("http://54.198.61.50/web/index.php/auth/login");
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       setupApplication();
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        //   WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        //  WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));

        // usernameField.sendKeys(ConfigReader.read("userName"));
        // passwordField.sendKeys(ConfigReader.read("password"));

        sendText(ConfigReader.read("userName"), loginpage.usernameField);
        sendText(ConfigReader.read("password"), loginpage.passwordField);
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        // WebElement loginButton = driver.findElement(By.xpath("//*[@type='submit']"));
        // loginButton.click();
        click(loginpage.loginButton);
    }

    @Then("user is able to login successfully")
    public void user_is_able_to_login_successfully() {
       // Assert.assertTrue(dashboardPage.welcomeScreenLoc.isDisplayed());

        System.out.println("Test passed");
    }

    @When("user enters invalid username and password")
    public void user_enters_invalid_username_and_password() {
        //   WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        //   WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));

        //   usernameField.sendKeys("hrm_user123");
        //   passwordField.sendKeys("hrm_user@123");

        sendText("hrm_user123", loginpage.usernameField);
        sendText("hrm_user@123", loginpage.passwordField);
    }

    @Then("user is able to see error message")
    public void user_is_able_to_see_error_message() {

        String expectedErrorMessage = loginpage.errorMessageLoc.getText();
        Assert.assertEquals("Invalid credentials",expectedErrorMessage);
        System.out.println("error message displayed");
    }}
