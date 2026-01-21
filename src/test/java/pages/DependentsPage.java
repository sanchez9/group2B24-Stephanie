package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

import java.util.List;

public class DependentsPage extends CommonMethods {

    @FindBy(xpath = "(//*[@class='oxd-button oxd-button--medium oxd-button--text'])[1]")
    public WebElement addButton;

    @FindBy(xpath = "//label[text()='Name']/following::input[1]")
    public WebElement nameField;

    @FindBy(css="div.oxd-select-text-input")
    public WebElement relationshipDropdown;

    @FindBy(css="div[role='listbox'] div")
    public List<WebElement> relationshipOptions;

    @FindBy(xpath="(//*[@class='oxd-input oxd-input--active'])[3]")
    public WebElement PleaseSpecifyField;

    @FindBy(xpath = "//label[normalize-space()='Date of Birth']/following::input[1]")
    public WebElement dateOfBirthInput;

    @FindBy(xpath ="//*[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    public WebElement SaveButton;

    //Editing Options

    @FindBy(xpath = "//*[@class='oxd-button oxd-button--medium oxd-button--ghost']")
    public WebElement CancelButton;

    //Editing Options

    @FindBy(xpath = "(//*[@class='oxd-icon-button oxd-table-cell-action-space'])[2]")
    public WebElement editButton;

    @FindBy(xpath = "(//*[@class='oxd-icon-button oxd-table-cell-action-space'])[1]")
    public WebElement deleteButton;

    @FindBy(xpath = "//div[@role='dialog']//button[contains(@class,'oxd-button--label-danger')]")
    public WebElement ConfirmDeleteBtn;

    @FindBy(xpath = "//*[@class='oxd-button oxd-button--medium oxd-button--ghost orangehrm-button-margin']")
    public WebElement NoCancelButton;

    @FindBy (xpath="//div[contains(@class,'oxd-table-header')]//div[contains(@class,'oxd-checkbox-wrapper')]")
    public WebElement CheckBoxSelectAll;

    @FindBy (xpath="//*[@class='oxd-button oxd-button--medium oxd-button--label-danger orangehrm-horizontal-margin']")
    public WebElement DeleteSelectedBtn;


    //Successful Save Alert
    @FindBy (xpath = "//*[@class='oxd-toast-container oxd-toast-container--bottom']")
    public WebElement SuccessMessage;

    //Successful Delete Message

    @FindBy(xpath = "//div[contains(@class,'oxd-toast--success')]")
    public WebElement SuccessDeleteToast;

    //Error Messages

    @FindBy(xpath = "//*[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")
    public List<WebElement> validationMessages;


//    @FindBy(xpath = "(//*[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'])[1]")
//    public WebElement nameFieldErrorMsg;
//
//    @FindBy(xpath="(//*[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'])[2]")
//    public WebElement relationshipErrorMsg;
//
//    @FindBy(xpath="(//*[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'])[4]")
//    public WebElement specifyErrorMsg;
//
//    @FindBy(xpath = "(//*[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'])[3]")
//    public WebElement DobErrorMsg;

    public DependentsPage() {
        PageFactory.initElements(driver, this);
    }
}



