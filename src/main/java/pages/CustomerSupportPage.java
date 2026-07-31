package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CustomerSupportPage {

    WebDriver driver;
    WebDriverWait wait;

    public CustomerSupportPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By contactUsLink = By.linkText("Contact Us");
    private By nameField = By.id("name");
    private By emailField = By.id("email");
    private By phoneField = By.id("phone");
    private By messageField = By.id("message");
    private By sendButton = By.xpath("//input[@value='Send to Customer Care']");
    private By successMessage = By.xpath("//p[contains(text(),'Thank')]");

    // Open Contact Us page
    public void openSupportForm() {

        wait.until(ExpectedConditions.elementToBeClickable(contactUsLink)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
    }

    // Enter form details
    public void enterSupportDetails(String name, String email, String phone, String message) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).clear();
        driver.findElement(nameField).sendKeys(name);

        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);

        driver.findElement(phoneField).clear();
        driver.findElement(phoneField).sendKeys(phone);

        driver.findElement(messageField).clear();
        driver.findElement(messageField).sendKeys(message);
    }

    // Submit form
    public void submitForm() {

        wait.until(ExpectedConditions.elementToBeClickable(sendButton)).click();
    }

    // Success message
    public boolean isSuccessMessageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage))
                .isDisplayed();
    }

    // Error validation
    public boolean isErrorMessageDisplayed() {

        String page = driver.getPageSource().toLowerCase();

        return page.contains("required")
                || page.contains("please")
                || page.contains("error");
    }
}