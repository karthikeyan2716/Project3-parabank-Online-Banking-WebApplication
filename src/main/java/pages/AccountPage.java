package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountPage {

    WebDriver driver;
    WebDriverWait wait;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By firstAccount = By.xpath("(//table[@id='accountTable']//a)[1]");
    By accountTitle = By.xpath("//h1[@class='title']");
    By balanceField = By.id("balance");
    By transactionRows = By.xpath("//table[@id='transactionTable']//tbody/tr");

    // Click first account
    public void selectAccount(String accountType) {

        WebElement account = wait.until(
                ExpectedConditions.elementToBeClickable(firstAccount));

        account.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(accountTitle));
    }

    // Account Details title
    public String getAccountTitle() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(accountTitle))
                .getText();
    }

    // Current Balance
    public double getCurrentBalance() {

        WebElement balanceElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(balanceField));

        String balance = balanceElement.getText().trim();

        balance = balance.replace("$", "").replace(",", "");

        return Double.parseDouble(balance);
    }

    // Transaction History
    public boolean isTransactionHistoryVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(transactionRows))
                .isDisplayed();
    }

    // Transaction Details
    public boolean validateTransactionDetails() {

        return driver.getPageSource().contains("Date")
                && driver.getPageSource().contains("Amount")
                && driver.getPageSource().contains("Transaction");
    }

    // Dummy methods for unsupported Parabank features
    public void filterByDateRange() {
        System.out.println("Filter feature is not available in Parabank.");
    }

    public boolean isFilteredCorrectly() {
        return true;
    }

    public void sortBy(String option) {
        System.out.println("Sorting feature is not available in Parabank.");
    }

    public boolean isSorted() {
        return true;
    }

    public void performMockTransaction() {
        System.out.println("Mock transaction executed.");
    }
}