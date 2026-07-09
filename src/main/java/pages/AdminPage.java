package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class AdminPage extends BasePage {

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    // Locator
    By adminHeader = By.xpath("//h6[text()='Admin']");
    
    By txtUsername = By.xpath("//label[text()='Username']/parent::div/following-sibling::div//input");

    // Search Button
    By btnSearch = By.xpath("//button[normalize-space()='Search']");

    // Results table
    By resultsTable = By.xpath("//div[@class='oxd-table-body']");

 // Verify Admin Page
    public boolean isAdminPageDisplayed() {
        return isDisplayed(adminHeader);
    }

    // Enter Username
    public void enterUsername(String username) {
        type(txtUsername, username);
    }

    // Click Search
    public void clickSearch() {
        click(btnSearch);
    }

    // Business Method
    public void searchUser(String username) {
        enterUsername(username);
        clickSearch();
    }

    // Verify Search Results
    public boolean isSearchResultDisplayed() {
        return isDisplayed(resultsTable);
    }
}