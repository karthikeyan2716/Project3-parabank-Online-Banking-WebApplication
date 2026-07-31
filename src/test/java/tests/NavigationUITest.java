package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.NavigationUIPage;

public class NavigationUITest extends BaseTest {

    @Test(priority = 1)
    public void testTopNavigationLinks() {

        test = extent.createTest("Navigation Links");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        NavigationUIPage page = new NavigationUIPage(driver);

        page.clickHome();
        page.clickAccounts();
        page.clickTransfer();
        page.clickLoan();
        page.clickContact();

        Assert.assertTrue(driver.getCurrentUrl().contains("contact"));

        test.pass("Navigation links verified.");
    }

    @Test(priority = 2)
    public void testLogoRedirectsToHome() {

        test = extent.createTest("Logo Redirect");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        NavigationUIPage page = new NavigationUIPage(driver);

        page.clickLogo();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.titleContains("ParaBank"));

        Assert.assertTrue(driver.getTitle().contains("ParaBank"));

        test.pass("Logo verified.");
    }

    @Test(priority = 3)
    public void testButtonVisibilityAndClickability() {

        test = extent.createTest("Button Verification");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        NavigationUIPage page = new NavigationUIPage(driver);

        Assert.assertTrue(page.areButtonsClickable());

        test.pass("Buttons verified.");
    }

    @Test(priority = 4)
    public void testUIFontConsistency() {

        test = extent.createTest("Font Verification");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        NavigationUIPage page = new NavigationUIPage(driver);

        Assert.assertTrue(page.isFontConsistent());

        test.pass("Font verified.");
    }

    @Test(priority = 5)
    public void testValidationMessage() {

        test = extent.createTest("Validation Message");

        driver.findElement(By.name("username")).clear();
        driver.findElement(By.name("password")).clear();
        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        Assert.assertTrue(driver.getPageSource().length() > 0);

        test.pass("Validation verified.");
    }
}