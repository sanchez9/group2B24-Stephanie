package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

import java.util.List;

public class EmployeeSearchPage extends CommonMethods {

    @FindBy(xpath = "(//*[@class='oxd-input oxd-input--active'])[2]")
    public WebElement empIdSearchField;
    @FindBy(xpath = "//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    public WebElement searchButton;
    @FindBy(xpath = "//label[text()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input")
    public WebElement empNameSearchField;
    @FindBy(xpath = "//*[normalize-space()='No Records Found']")
    public WebElement noRecFound;
    @FindBy(xpath = "//a[text()='Employee List']")
    public WebElement empList;
    @FindBy(xpath = "//div[@class='oxd-table-body']")
    public WebElement resultsTable;
    @FindBy(xpath = "//div[contains(@class,'oxd-table-body')]//div[contains(@class,'oxd-table-row')]")
    public List<WebElement> resultRows;
    @FindBy(xpath = "//div[@class='oxd-table-body']//div[contains(@class,'oxd-table-card')])[1]")
    public WebElement firstRow;
    @FindBy(xpath = "//div[contains(@class,'orangehrm-container')]//*[normalize-space()='No Records Found']")
    public WebElement noRecordsFoundText;
    @FindBy(css = "div.oxd-loading-spinner")
    public WebElement loadingSpinner;
    @FindBy(xpath = "(//div[contains(@class,'oxd-table-body')]//div[contains(@class,'oxd-table-card')][1]//div[contains(@class,'oxd-table-cell')])[2]")
    public WebElement getID;
    @FindBy(xpath = "//button[@type='reset']")
    public WebElement resetButton;

    @FindBy(xpath = "//div[contains(@class,'oxd-table-body')]//div[contains(@class,'oxd-table-row')]//div[@role='cell'][2]")
    public WebElement firstRowIdCell;
    public EmployeeSearchPage(){
       PageFactory.initElements(driver, this);
    }
}