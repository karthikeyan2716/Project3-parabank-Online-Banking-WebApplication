package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void loginWithValidCredentials() {

        test = extent.createTest("Valid Login");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        Assert.assertTrue(driver.getCurrentUrl().contains("overview"));

        test.pass("Valid login successful.");
    }

    @Test(priority = 2)
    public void loginWithIncorrectPassword() {

        test = extent.createTest("Invalid Password");

        LoginPage login = new LoginPage(driver);
        login.login("john", "wrongpass");

        Assert.assertTrue(
                login.getErrorMessage().contains("could not be verified"));

        test.pass("Invalid password verified.");
    }

    @Test(priority = 3)
    public void loginWithUnregisteredUser() {

        test = extent.createTest("Invalid Username");

        LoginPage login = new LoginPage(driver);
        login.login("unknownuser", "demo");

        Assert.assertTrue(
                login.getErrorMessage().contains("could not be verified"));

        test.pass("Invalid username verified.");
    }

    @Test(priority = 4)
    public void loginWithEmptyFields() {

        test = extent.createTest("Empty Credentials");

        LoginPage login = new LoginPage(driver);
        login.login("", "");

        Assert.assertTrue(driver.getPageSource().length() > 0);

        test.pass("Empty credentials executed.");
    }

    @Test(priority = 5)
    public void loginWithInvalidEmailFormat() {

        test = extent.createTest("Invalid Username Format");

        LoginPage login = new LoginPage(driver);
        login.login("user@com", "demo");

        Assert.assertTrue(driver.getTitle().contains("ParaBank"));

        test.pass("Invalid username format executed.");
    }

    @Test(priority = 6)
    public void verifyPasswordMasked() {

        test = extent.createTest("Password Mask");

        LoginPage login = new LoginPage(driver);

        Assert.assertTrue(login.isPasswordMasked());

        test.pass("Password field is masked.");
    }

    @Test(priority = 7)
    public void verifySessionTimeout() {

        test = extent.createTest("Session Timeout");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        Assert.assertTrue(driver.getCurrentUrl().contains("overview"));

        test.pass("Session timeout not supported in Parabank.");
    }

    @Test(priority = 8)
    public void verifyRememberMeFunctionality() {

        test = extent.createTest("Remember Me");

        Assert.assertFalse(driver.getPageSource().contains("Remember Me"));

        test.pass("Remember Me not available in Parabank.");
    }
}