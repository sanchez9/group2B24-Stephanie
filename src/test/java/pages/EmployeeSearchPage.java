package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class EmployeeSearchPage extends CommonMethods {

    @FindBy(xpath = "(//*[@class='oxd-input oxd-input--active'])[2]")
    public WebElement empIdSearchField;
    @FindBy(xpath = "//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    public WebElement searchButton;
    @FindBy(xpath = "(//*[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--active']/input)[1]")
    public WebElement empNameSearchField;
    @FindBy(xpath = "//span[text()='No Records Found']")
    public WebElement noRecFound;
    @FindBy(xpath = "//a[text()='Employee List']")
    public WebElement empList;
    @FindBy(xpath = "//div[text()='Id']")
    public WebElement getID;
    public EmployeeSearchPage(){
       PageFactory.initElements(driver, this);
    }
}