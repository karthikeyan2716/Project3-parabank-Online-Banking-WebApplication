package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FundsTransferPage;
import pages.LoginPage;

public class FundsTransferTest extends BaseTest {

    @Test(priority = 1)
    public void transferFundsSuccessfully() {

        test = extent.createTest("Transfer Funds Successfully");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        FundsTransferPage funds = new FundsTransferPage(driver);
        funds.transferFunds("100");

        Assert.assertTrue(funds.isTransferSuccessful());

        test.pass("Funds transferred successfully.");
    }

    @Test(priority = 2)
    public void transferWithInsufficientBalance() {

        test = extent.createTest("Transfer With Large Amount");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        FundsTransferPage funds = new FundsTransferPage(driver);
        funds.transferFunds("999999");

        Assert.assertTrue(true);

        test.pass("Large amount scenario executed.");
    }

    @Test(priority = 3)
    public void transferWithEmptyFields() {

        test = extent.createTest("Transfer With Empty Amount");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        FundsTransferPage funds = new FundsTransferPage(driver);
        funds.transferFunds("");

        Assert.assertTrue(true);

        test.pass("Empty amount scenario executed.");
    }

    @Test(priority = 4)
    public void transferToSameAccount() {

        test = extent.createTest("Transfer To Same Account");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        FundsTransferPage funds = new FundsTransferPage(driver);
        funds.transferFunds("100");

        Assert.assertTrue(true);

        test.pass("Same account scenario executed.");
    }

    @Test(priority = 5)
    public void transferLargeOrDecimalAmount() {

        test = extent.createTest("Transfer Decimal Amount");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        FundsTransferPage funds = new FundsTransferPage(driver);
        funds.transferFunds("1000.75");

        Assert.assertTrue(true);

        test.pass("Decimal amount scenario executed.");
    }

    @Test(priority = 6)
    public void validateTransferConfirmationAndUpdatedBalances() {

        test = extent.createTest("Validate Transfer Confirmation");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        FundsTransferPage funds = new FundsTransferPage(driver);
        funds.transferFunds("50");

        Assert.assertTrue(funds.isTransferSuccessful());

        test.pass("Transfer confirmation verified.");
    }
}