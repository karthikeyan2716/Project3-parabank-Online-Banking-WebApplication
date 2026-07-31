package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FundsTransferPage {

    WebDriver driver;
    WebDriverWait wait;

    public FundsTransferPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By transferFundsLink = By.linkText("Transfer Funds");
    private By amount = By.id("amount");
    private By transferButton = By.xpath("//input[@value='Transfer']");
    private By successMessage = By.xpath("//h1[contains(text(),'Transfer Complete')]");

    public void transferFunds(String transferAmount) {

        wait.until(ExpectedConditions.elementToBeClickable(transferFundsLink)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(amount)).clear();
        driver.findElement(amount).sendKeys(transferAmount);

        wait.until(ExpectedConditions.elementToBeClickable(transferButton)).click();
    }

    public boolean isTransferSuccessful() {

        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(successMessage))
                    .isDisplayed();
        } catch (Exception e) {
            return driver.getPageSource().contains("Transfer Complete");
        }
    }
}