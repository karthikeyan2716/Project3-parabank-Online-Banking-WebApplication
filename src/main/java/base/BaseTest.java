package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.LoginPage;
import utils.ExtentManager;

public class BaseTest {

    public WebDriver driver;
    public LoginPage loginPage;

    public static ExtentReports extent;
    public static ExtentTest test;

    @BeforeSuite
    public void setupExtent() {
        extent = ExtentManager.createInstance();
    }

    @BeforeMethod(alwaysRun = true)
    public void setup() {

        if (extent == null) {
            extent = ExtentManager.createInstance();
        }

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownExtent() {

        if (extent != null) {
            extent.flush();
        }
    }
}