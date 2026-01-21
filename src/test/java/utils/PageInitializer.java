package utils;

import pages.*;

public class PageInitializer {
    public static EmployeeSearchPage employeeSearchPage;
    public static LoginPage loginpage;
    public static DashboardPage dashboardPage;
    public static AddEmployeePage addEmployeePage;
    public static DependentsPage dependentsPage;
    public static MyInfoPage myInfoPage;
    public static AddEmployeePages addEmployeePages;

    public static void initializePageObjects(){
        employeeSearchPage=new EmployeeSearchPage();
        loginpage=new LoginPage();
        dashboardPage=new DashboardPage();
        addEmployeePage=new AddEmployeePage();
        dependentsPage = new DependentsPage();
        myInfoPage = new MyInfoPage();
        addEmployeePages = new AddEmployeePages();
    }
}
