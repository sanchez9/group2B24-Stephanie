package utils;

import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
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

public class CommonMethods extends PageInitializer{
    public static WebDriver driver;
    public static void setupApplication() throws IOException {
        // read the properties file and launch the browser specified in it.
        // the switch launches the browser set in the properties file without changing the code.
        switch (ConfigReader.read("browser")){
            case "Chrome":
                driver = new ChromeDriver();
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
        driver.manage().window().maximize();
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


    public boolean isDisplayed(WebElement element) {
        try {
            getWait().until(ExpectedConditions.visibilityOf(element));
            boolean displayed = element.isDisplayed();
            Assert.assertTrue("Element should be displayed on the page",displayed);
            return displayed;
        } catch (TimeoutException | NoSuchElementException e) {
            Assert.fail("Element is not displayed on the page. Exception: " + e.getMessage());
            return false; // This will never be reached but satisfies method return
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
}
