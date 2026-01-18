package utils;

import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.EmployeeSearchPage;
import pages.LoginPage;

public class PageInitializer {
    public static EmployeeSearchPage employeeSearchPage;
    public static LoginPage loginpage;
    public static DashboardPage dashboardPage;
    public static AddEmployeePage addEmployeePage;
    public static void initializePageObjects(){
        employeeSearchPage=new EmployeeSearchPage();
        loginpage=new LoginPage();
        dashboardPage=new DashboardPage();
        addEmployeePage=new AddEmployeePage();
    }
}
