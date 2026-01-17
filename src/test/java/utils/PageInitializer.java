package utils;

import pages.EmployeeSearchPage;

public class PageInitializer {
    public static EmployeeSearchPage employeeSearchPage;
    public static void initializePageObjects(){
        employeeSearchPage=new EmployeeSearchPage();
    }
}
