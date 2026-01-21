package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class DashboardPage extends CommonMethods {
    @FindBy(xpath = "//span[text()='PIM']")
    public WebElement pimOption;

    @FindBy(xpath = "//*[text()='Employee List']")
    public WebElement empListOption;

    @FindBy(xpath = "(//*[@class='oxd-topbar-body-nav-tab-item'])[3]")
    public WebElement addEmpOption;

    @FindBy (xpath= "//*[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']")
    public WebElement dashboardTxt;


    public DashboardPage(){
        PageFactory.initElements(driver, this);
    }
}
