package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CustomerSupportPage;
import pages.LoginPage;

import java.time.Duration;

public class CustomerSupportTest extends BaseTest {

    @Test(priority = 1)
    public void openSupportFormTest() {

        test = extent.createTest("Access Customer Support Form");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        CustomerSupportPage support = new CustomerSupportPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        support.openSupportForm();

        wait.until(ExpectedConditions.urlContains("contact"));

        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("contact"));

        test.pass("Support form opened successfully.");
    }

    @Test(priority = 2)
    public void submitSupportFormWithValidData() {

        test = extent.createTest("Submit Valid Support Form");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        CustomerSupportPage support = new CustomerSupportPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        support.openSupportForm();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

        support.enterSupportDetails(
                "Shiv Kumar",
                "shiv@test.com",
                "9876543210",
                "Need help with my account.");

        support.submitForm();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Thank')]")));

        Assert.assertTrue(support.isSuccessMessageDisplayed());

        test.pass("Support form submitted successfully.");
    }

    @Test(priority = 3)
    public void submitSupportFormWithEmptyFields() {

        test = extent.createTest("Submit Empty Support Form");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        CustomerSupportPage support = new CustomerSupportPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        support.openSupportForm();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

        support.enterSupportDetails("", "", "", "");

        support.submitForm();

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        Assert.assertTrue(support.isErrorMessageDisplayed());

        test.pass("Validation message displayed successfully.");
    }

    @Test(priority = 4)
    public void verifySupportConfirmationMessage() {

        test = extent.createTest("Verify Confirmation Message");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        CustomerSupportPage support = new CustomerSupportPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        support.openSupportForm();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

        support.enterSupportDetails(
                "Ravi",
                "ravi@mail.com",
                "9876501234",
                "Checking customer support.");

        support.submitForm();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Thank')]")));

        Assert.assertTrue(support.isSuccessMessageDisplayed());

        test.pass("Confirmation message displayed successfully.");
    }
}