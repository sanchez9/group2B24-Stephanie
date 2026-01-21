package utils;

import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.function.BooleanSupplier;

import org.openqa.selenium.By;

public class CommonMethods extends PageInitializer{
    public static WebDriver driver;

    protected String SAVED_EMP_ID;
    protected String SAVED_EMP_NAME;

    public static void setupApplication() throws IOException {
        // read the properties file and launch the browser specified in it.
        // the switch launches the browser set in the properties file without changing the code.
        switch (ConfigReader.read("browser")){
            case "Chrome":
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
                options.addArguments("--disable-gpu");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");

                driver = new ChromeDriver(options);
                break;
            case "Firefox":
                driver= new FirefoxDriver();
                break;
            case "Edge":
                driver=new EdgeDriver();
                break;
            default:
                throw new RemoteException("Invalid Browser Name");
        }
       // driver.manage().window().maximize();
        driver.get(ConfigReader.read("url"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Constants.IMPLICIT_WAIT));
        //this method will call all the objects when we launch the application
        initializePageObjects();
    }
    //post condition for whole application
    public void closeBrowser() {
        if(driver!= null) {
            driver.quit();
        }
    }

    //This method creates and returns a reusable explicit wait object
    public WebDriverWait getWait(){
        return new WebDriverWait(driver,Duration.ofSeconds(Constants.EXPLICIT_WAIT));
    }

    //waits for element to bi clickable
    public  void waitForElementToBeClickable(WebElement element){
        getWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    //will wait for element to bi visible
    public void waitForElementToBeVisible(WebElement element){
        getWait().until(ExpectedConditions.visibilityOf(element));
    }

    //waits for element to be clickable and then clicks
    public  void click(WebElement element){
        waitForElementToBeClickable(element);
        element.click();
    }

    public void sendText(String text, WebElement element){
        waitForElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
    }
    //overload sendText
    public void sendText(WebElement element,String text){
        waitForElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
    }

    public void clear(WebElement element) {
        element.clear();
    }
    public void saveEmployee(String name, String id) {
        SAVED_EMP_NAME = name;
        SAVED_EMP_ID = id;
    }

    public String getSavedEmpId() {
        if (SAVED_EMP_ID == null) {
            throw new RuntimeException("SAVED_EMP_ID not set");
        }
        return SAVED_EMP_ID;
    }

    public String getSavedEmpName() {
        if (SAVED_EMP_NAME == null || SAVED_EMP_NAME.isEmpty()) {
            throw new RuntimeException("SAVED_EMP_NAME not set");
        }
        return SAVED_EMP_NAME;
    }
    public boolean isNoRecordsFound() {
        try {
            return employeeSearchPage.noRecFound.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void createEmployeeFromFullName(String fullName) {
        click(addEmployeePage.addEmployee);

        String[] parts = fullName.trim().split("\\s+");
        String firstName = parts[0];
        String lastName = parts.length > 1 ? parts[1] : "Test";

        sendText(firstName, addEmployeePage.firstName);
        sendText(lastName, addEmployeePage.lastName);
        click(addEmployeePage.saveButton);
    }

    public void validateExactEmployeeId(String expectedId) {
        waitForElementToBeVisible(employeeSearchPage.getID);
        String actualId = employeeSearchPage.getID.getText().trim();
        Assert.assertEquals(expectedId, actualId);
    }

    //this method will search for an employee by name
    public void searchEmployeeByName(String name) {
        sendText(name, employeeSearchPage.empNameSearchField);
        employeeSearchPage.empNameSearchField.sendKeys(Keys.ENTER);
        click(employeeSearchPage.searchButton);
        waitForSearchToFinish();
    }

    //this method will search for an employee by empID
    public void searchEmployeeByID(String employeeID) {
        sendText(employeeID, employeeSearchPage.empIdSearchField);
        click(employeeSearchPage.searchButton);
        waitForSearchToFinish();
    }
    public void waitForSearchToFinish() {
        // 1) wait until spinner disappears (if it exists)
        try {
            getWait().until(driver ->
                    driver.findElements(By.cssSelector("div.oxd-loading-spinner")).size() == 0
            );
        } catch (Exception ignored) {}
        // 2) then wait until either results OR no records shows up
        getWait().until(driver ->
                driver.findElements(By.xpath("//div[contains(@class,'oxd-table-body')]//div[contains(@class,'oxd-table-row')]")).size() > 0
                        || driver.findElements(By.xpath("//*[normalize-space()='No Records Found']")).size() > 0
        );
    }

    // Used for non-existing / special characters
    public void validateNoRecordsFound() {
        if (!isDisplayed(employeeSearchPage.noRecFound)) {
            throw new AssertionError("'No Records Found' message was expected but not displayed.");
        }
    }

    // Used ONLY when searching by Employee ID
    public void validateExactEmployeeIdDisplayed(String expectedId) {
        waitForSearchToFinish();
        String actualId = employeeSearchPage.firstRowIdCell.getText().trim();
        Assert.assertEquals("Employee ID mismatch.", expectedId, actualId);
    }

    public boolean isDisplayed(WebElement element) {
        try {
            getWait().until(ExpectedConditions.visibilityOf(element));
            Assert.assertTrue("Element should be displayed", element.isDisplayed());
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            Assert.fail("Element is not displayed. " + e.getMessage());
            return false;
        }
    }

    //this method validates by attribute value, passing expected results as a String, and element(for the actual results)
    //not sure about attributeToBeNotEmpty() method
    public void fieldValueValidationByValue(String expectedValue, WebElement element){
        getWait().until(ExpectedConditions.attributeToBeNotEmpty(element,"value"));
        String actualValue=element.getAttribute("value");
        Assert.assertEquals(expectedValue,actualValue);
    }

    // overloading the above method With optional custom message
    public void fieldValueValidationByValue(String expectedValue, WebElement element, String message){
        getWait().until(ExpectedConditions.attributeToBeNotEmpty(element, "value"));
        String actualValue = element.getAttribute("value");

        Assert.assertEquals(message, expectedValue, actualValue);
    }

    //this method validates by attribute Text, passing expected results as a String, and element(for the actual results)
    public void fieldValueValidationByText(String expectedValue, WebElement element){
        getWait().until(ExpectedConditions.visibilityOf(element));
        String actualValue=element.getText();
        Assert.assertEquals(expectedValue,actualValue);
    }

    // overloading the above method With optional custom message
    public void fieldValueValidationByText(String expectedValue, WebElement element, String message){
        try {
            // Wait until element is visible
            getWait().until(ExpectedConditions.visibilityOf(element));

            // Get actual text and trim whitespace
            String actualValue = element.getText().trim();

            // Assertion with custom message
            Assert.assertEquals( message,expectedValue, actualValue);
        } catch (TimeoutException e) {
            Assert.fail(message + " - Element was not visible on the page.");
        }
    }

    public byte[] takeScreenshot(String fileName){
        //it accepts array of byte in cucumber for the screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        byte[] picByte = ts.getScreenshotAs(OutputType.BYTES);
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(sourceFile,
                    new File(Constants.SCREENSHOT_FILEPATH +
                            fileName+" "+
                            getTimeStamp("yyyy-MM-dd-HH-mm-ss")+".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return picByte;
    }

    public String getTimeStamp(String pattern){
        //this method will return the timestamp which we will add in ss method
        Date date = new Date();

        //yyyy-mm-dd-hh-mm-ss
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.format(date);
    }

    public void login() throws IOException {
        sendText(ConfigReader.read("userName"),loginpage.usernameField);
        sendText(ConfigReader.read("password"),loginpage.passwordField);
        click(loginpage.loginButton);
}
    public void selectFromCustomDropdown(
            WebElement dropdown,
            List<WebElement> options,
            String value) {

        click(dropdown);

        getWait().until(ExpectedConditions.visibilityOfAllElements(options));

        for (WebElement option : options) {
            if (option.getText().trim().equalsIgnoreCase(value)) {
                option.click();
                return;
            }
        }

        throw new RuntimeException("Option not found in dropdown: " + value);
    }

    public void waitForVisibility(WebElement element) {
        getWait().until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForInvisibility(WebElement element) {

        getWait().until(ExpectedConditions.invisibilityOf(element));
    }

    public boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    public void waitForCondition(int seconds, BooleanSupplier condition) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(driver -> condition.getAsBoolean());

    }

    public boolean isAnyElementDisplayed(WebElement... elements) {
        for (WebElement element : elements) {
            try {
                if (element != null && element.isDisplayed()) {
                    return true;
                }
            } catch (Exception ignored) {
            }
        }
        return false;
    }

    public void waitForLoaderToDisappear() {

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.cssSelector("div.oxd-form-loader")
            ));
        } catch (TimeoutException e) {

        }
    }
}



