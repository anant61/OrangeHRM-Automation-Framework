package testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.LoginPage;
import utilities.ExtentManager;


public class LoginTest {

    WebDriver driver;

    ExtentReports extent;

    ExtentTest test;

    @BeforeMethod
    public void test() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://opensource-demo.orangehrmlive.com/");

        extent = ExtentManager.getReport();
    }

    @Test
    public void testhrm() {

        test = extent.createTest("Valid Login Test");

        LoginPage obj = new LoginPage(driver);

        obj.enterUsername("Admin");

        obj.enterPassword("admin123");

        obj.submitlogin();

        Assert.assertTrue(obj.checkdash());

        test.pass("Login Successful");

        obj.clickpim();

        obj.clickAddEmployee();

        obj.enterFirstName("Anant");

        obj.enterLastName("Yadav");

        obj.clickSave();

        obj.profilebutton();

        obj.logout();
    }

    @Test
    public void invalidLoginTest() {

        test = extent.createTest("Invalid Login Test");

        LoginPage obj = new LoginPage(driver);

        obj.enterUsername("wrong");

        obj.enterPassword("wrong123");

        obj.submitlogin();

        Assert.assertTrue(obj.checkerror());

        test.pass("Invalid Login Verified");
    }

    @AfterMethod
    public void closeBrowser() {

        extent.flush();

        driver.quit();
    }
}