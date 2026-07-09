package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class AdminTest extends BaseTest {

    @Test
    public void verifyAdminPage() {

        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));

        DashboardPage dashboard = new DashboardPage(driver);

        Assert.assertTrue(dashboard.isDashboardDisplayed());

        dashboard.clickAdmin();

        AdminPage admin = new AdminPage(driver);

        Assert.assertTrue(admin.isAdminPageDisplayed());

        // Search User
        admin.searchUser("Admin");

        // Verify Results
        Assert.assertTrue(admin.isSearchResultDisplayed());

        System.out.println("User Search Successful");
    }
}