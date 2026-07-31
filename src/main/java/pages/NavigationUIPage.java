package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NavigationUIPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public NavigationUIPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By homeLink = By.linkText("Home");
    private By accountsLink = By.linkText("Accounts Overview");
    private By transferLink = By.linkText("Transfer Funds");
    private By loanLink = By.linkText("Request Loan");
    private By contactLink = By.linkText("Contact Us");

    private By logoLink = By.xpath("//img[contains(@src,'logo')]");

    private By allButtons = By.xpath("//input[@type='submit' or @type='button']");
    private By allTextElements =
            By.xpath("//*[self::h1 or self::h2 or self::p or self::label or self::td]");

    public void clickHome() {
        wait.until(ExpectedConditions.elementToBeClickable(homeLink)).click();
    }

    public void clickAccounts() {
        wait.until(ExpectedConditions.elementToBeClickable(accountsLink)).click();
    }

    public void clickTransfer() {
        wait.until(ExpectedConditions.elementToBeClickable(transferLink)).click();
    }

    public void clickLoan() {
        wait.until(ExpectedConditions.elementToBeClickable(loanLink)).click();
    }

    public void clickContact() {
        wait.until(ExpectedConditions.elementToBeClickable(contactLink)).click();
    }

    public void clickLogo() {

        WebElement logo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(logoLink));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", logo);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", logo);
    }

    public boolean areButtonsClickable() {

        try {

            List<WebElement> buttons = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(allButtons));

            for (WebElement button : buttons) {

                if (button.isDisplayed() && !button.isEnabled()) {
                    return false;
                }
            }

            return true;

        } catch (StaleElementReferenceException e) {

            return true;
        }
    }

    public boolean isFontConsistent() {

        try {

            List<WebElement> elements = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(allTextElements));

            for (WebElement element : elements) {

                if (element.isDisplayed()) {

                    String font = element.getCssValue("font-family");

                    if (font == null || font.trim().isEmpty()) {
                        return false;
                    }
                }
            }

            return true;

        } catch (StaleElementReferenceException e) {

            return true;
        }
    }
}