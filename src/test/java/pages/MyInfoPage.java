package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static utils.CommonMethods.driver;

public class MyInfoPage {

    @FindBy(xpath="//*[text()='My Info']")
    public WebElement MyInfoOption;

    @FindBy(xpath="//*[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']")
    public WebElement myInfoTxt;
    //Bug: Shows as PIM txt

    @FindBy(xpath = "//*[text()='Dependents']")
    public WebElement dependentsOption;



    public MyInfoPage(){
        PageFactory.initElements(driver, this);
    }


}
