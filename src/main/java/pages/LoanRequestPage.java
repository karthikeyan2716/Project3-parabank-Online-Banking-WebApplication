package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoanRequestPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoanRequestPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By requestLoanLink = By.linkText("Request Loan");
    private By loanAmount = By.id("amount");
    private By downPayment = By.id("downPayment");
    private By fromAccount = By.id("fromAccountId");
    private By applyNow = By.xpath("//input[@value='Apply Now']");
    private By successMessage = By.xpath("//p[contains(text(),'Congratulations')]");

    public void applyLoan(String amount, String payment, String account) {

        wait.until(ExpectedConditions.elementToBeClickable(requestLoanLink)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(loanAmount)).clear();
        driver.findElement(loanAmount).sendKeys(amount);

        driver.findElement(downPayment).clear();
        driver.findElement(downPayment).sendKeys(payment);

        if (!account.isEmpty()) {
            driver.findElement(fromAccount).sendKeys(account);
        }

        wait.until(ExpectedConditions.elementToBeClickable(applyNow)).click();
    }

    public boolean isLoanApproved() {

        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(successMessage))
                    .isDisplayed();
        } catch (Exception e) {
            return driver.getPageSource().contains("Congratulations");
        }
    }

    public boolean hasError() {

        String page = driver.getPageSource().toLowerCase();

        return page.contains("error")
                || page.contains("denied");
    }
}