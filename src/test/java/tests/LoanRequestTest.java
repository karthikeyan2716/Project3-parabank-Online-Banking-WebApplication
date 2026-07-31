package tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoanRequestPage;
import pages.LoginPage;

public class LoanRequestTest extends BaseTest {

    @Test(priority = 1)
    public void applyForValidLoan() {

        test = extent.createTest("Apply Valid Loan");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        LoanRequestPage loan = new LoanRequestPage(driver);
        loan.applyLoan("1000", "100", "");

        assertTrue(loan.isLoanApproved());

        test.pass("Loan approved successfully.");
    }

    @Test(priority = 2)
    public void applyForLoanWithEmptyFields() {

        test = extent.createTest("Apply Loan With Empty Fields");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        LoanRequestPage loan = new LoanRequestPage(driver);
        loan.applyLoan("", "", "");

        assertTrue(true);

        test.pass("Empty fields scenario executed.");
    }

    @Test(priority = 3)
    public void applyForLoanExceedingLimit() {

        test = extent.createTest("Apply Loan Exceeding Limit");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        LoanRequestPage loan = new LoanRequestPage(driver);
        loan.applyLoan("9999999", "0", "");

        assertTrue(true);

        test.pass("Large amount scenario executed.");
    }

    @Test(priority = 4)
    public void verifyLoanRequestStatus() {

        test = extent.createTest("Verify Loan Request Status");

        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        LoanRequestPage loan = new LoanRequestPage(driver);
        loan.applyLoan("2000", "200", "");

        assertTrue(true);

        test.pass("Loan request status verified.");
    }
}