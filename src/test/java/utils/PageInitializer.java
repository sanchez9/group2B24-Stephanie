package utils;

import pages.*;


public class PageInitializer {

    public static EmployeeSearchPage employeeSearchPage;
    public static DependentsPage dependentsPage;
    public static LoginPage loginPage;
    public static DashboardPage dashboardPage;
    public static MyInfoPage myInfoPage;



    public static void initializePageObjects(){
        employeeSearchPage=new EmployeeSearchPage();
        dependentsPage = new DependentsPage();
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
        myInfoPage = new MyInfoPage();




    }
}
