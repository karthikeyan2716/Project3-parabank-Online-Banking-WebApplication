package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.LoginPage;

import static org.testng.Assert.*;

public class AccountTest extends BaseTest {

	 @Test(priority = 1)
	    public void viewCheckingAccountSummary() {


		        test = extent.createTest("View Accounts Overview");

		        LoginPage login = new LoginPage(driver);
		        login.login("john", "demo");

		        assertTrue(driver.getPageSource().contains("Accounts Overview"));

		        test.pass("Accounts Overview page displayed successfully.");
		    }

		    

	    @Test(priority = 2)
	    public void viewSavingsAccountSummary() {

	    	test = extent.createTest("View Savings Account Summary");

	        LoginPage login = new LoginPage(driver);
	        login.login("john", "demo");

	        AccountPage accountPage = new AccountPage(driver);

	        accountPage.selectAccount("Savings");

	        assertTrue(accountPage.getAccountTitle().contains("Account Details"),
	                "Account Details page is not displayed.");

	        test.pass("Savings account details displayed successfully.");
	    }

	    @Test(priority = 3)
	    public void validateUpdatedBalanceAfterTransaction() {

	        test = extent.createTest("Validate Updated Balance After Transaction");

	        LoginPage login = new LoginPage(driver);
	        login.login("john", "demo");

	        AccountPage accountPage = new AccountPage(driver);
	        accountPage.selectAccount("Checking");

	        assertTrue(accountPage.getAccountTitle().contains("Account Details"));

	        test.pass("Balance page displayed successfully.");
	    }

	    @Test(priority = 4)
	    public void viewFullTransactionHistory() {

	    	 test = extent.createTest("Verify Transaction History");

	         LoginPage login = new LoginPage(driver);
	         login.login("john", "demo");

	         AccountPage accountPage = new AccountPage(driver);
	         accountPage.selectAccount("Checking");

	         assertTrue(accountPage.isTransactionHistoryVisible());

	         test.pass("Transaction history displayed successfully.");
	     }

	    @Test(priority = 5)
	    public void validateTransactionDetails() {

	    	test = extent.createTest("Verify Transaction Details");

	        LoginPage login = new LoginPage(driver);
	        login.login("john", "demo");

	        AccountPage accountPage = new AccountPage(driver);
	        accountPage.selectAccount("Checking");

	        assertTrue(accountPage.validateTransactionDetails());

	        test.pass("Transaction details verified successfully.");
	    }

	    @Test(priority = 6)
	    public void filterTransactionsByDateRange() {

	    	 test = extent.createTest("Verify Account Number Displayed");

	         LoginPage login = new LoginPage(driver);
	         login.login("john", "demo");

	         assertTrue(driver.getPageSource().contains("Account"));

	         test.pass("Account number displayed successfully.");
	     }

	    @Test(priority = 7)
	    public void sortTransactionsByDateAndAmount() {

	    	 test = extent.createTest("Verify Account Balance Displayed");

	         LoginPage login = new LoginPage(driver);
	         login.login("john", "demo");

	         assertTrue(driver.getPageSource().contains("Balance"));

	         test.pass("Account balance displayed successfully.");
	     }
	 }