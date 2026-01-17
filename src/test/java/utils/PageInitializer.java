package utils;

import pages.EmployeeSearchPage;
import pages.LoginPage;

public class PageInitializer {
    public static EmployeeSearchPage employeeSearchPage;
    public static LoginPage loginpage;
    public static void initializePageObjects(){
        employeeSearchPage=new EmployeeSearchPage();
        loginpage=new LoginPage();
    }
}
