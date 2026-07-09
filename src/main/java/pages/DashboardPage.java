package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class DashboardPage extends BasePage{

    WebDriver driver;
    WebDriverWait wait;

    public DashboardPage(WebDriver driver) {
    	super(driver);
    }

    // Locators
    By dashboardHeading =
            By.xpath("//h6[contains(@class,'oxd-topbar-header-breadcrumb-module')]");

    By profileIcon =
            By.cssSelector(".oxd-userdropdown-tab");

    By logoutLink =
            By.xpath("//a[text()='Logout']");
    
    By adminMenu = By.xpath("//span[text()='Admin']");

    // Methods
    public boolean isDashboardDisplayed() {
        return isDisplayed(dashboardHeading);
    }
    
    public void clickAdmin() {
        click(adminMenu);
    }

    public void clickProfile() {
        click(profileIcon);
    }

    public void clickLogout() {
        click(logoutLink);
    }
    public void logout() {
        clickProfile();
        clickLogout();
    }
}