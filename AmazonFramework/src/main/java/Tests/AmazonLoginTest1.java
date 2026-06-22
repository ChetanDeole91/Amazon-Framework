package Tests;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import AmazonFramework.AmazonFramework.HomePage;
import AmazonFramework.AmazonFramework.LoginPage1;
import base.BaseTest1;

public class AmazonLoginTest1 extends BaseTest1 {
	
	@DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"chetandeole312@gmail.com", "ChetanD@312", "success", "Amazon.in"},
            {"chetandeole312@gmail.com", "WrongPassword", "error", "Your password is incorrect"},
            {"invalidEmail@", "SomePassword", "error", "We cannot find an account"},
            {"", "SomePassword", "error", "Enter your email"},
           // {"validEmail@example.com", "", "error", "Enter your password"}
        };
    }

	@Test(dataProvider = "loginData")
    public void loginTest(String email, String password, String outcome, String expectedMessage) {
        // Open a new tab with Amazon home page
        ((JavascriptExecutor) driver).executeScript("window.open('https://www.amazon.in','_blank');");

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));

        // Navigate to Sign In
        HomePage homePage = new HomePage(driver);
        homePage.clickSignIn();

        // Perform login
        LoginPage1 loginPage = new LoginPage1(driver);
        loginPage.login(email, password);

        if (outcome.equals("success")) {
            String actualTitle = homePage.getTitle();
            Assert.assertTrue(actualTitle.contains(expectedMessage),
                    "FAIL: Expected title to contain '" + expectedMessage + "' but got '" + actualTitle + "'");
        } else {
            if (loginPage.isErrorMessageDisplayed()) {
                String actualError = loginPage.getErrorMessage();
                Assert.assertTrue(actualError.contains(expectedMessage),
                        "FAIL: Expected error '" + expectedMessage + "' but got '" + actualError + "'");
            } else {
                Assert.fail("FAIL: Expected error message but none was displayed.");
            }
        }

        // Close tab and return to main window
        driver.close();
        driver.switchTo().window(tabs.get(0));
    }

	/*
	@DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"chetandeole312@gmail.com", "ChetanD@312", "success", "Amazon.in"},
            {"chetandeole312@gmail.com", "WrongPassword", "error", "Your password is incorrect"},
            {"invalidEmail@example.com", "SomePassword", "error", "We cannot find an account"},
            {"", "SomePassword", "error", "Enter your email"},
            {"validEmail@example.com", "", "error", "Enter your password"}
            };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String email, String password, String outcome, String expectedMessage) {
        LoginPage1 loginPage = new LoginPage1(driver);
        loginPage.login(email, password);

        if (outcome.equals("success")) {
            HomePage homePage = new HomePage(driver);
            String actualTitle = homePage.getTitle();
            Assert.assertTrue(actualTitle.contains(expectedMessage),
                    "FAIL: Expected title to contain '" + expectedMessage + "' but got '" + actualTitle + "'");
        } 
        if (outcome.equals("error")) {
            if (loginPage.isErrorMessageDisplayed()) {
                String actualError = loginPage.getErrorMessage();
                Assert.assertTrue(actualError.contains(expectedMessage),
                        "FAIL: Expected error '" + expectedMessage + "' but got '" + actualError + "'");
            } else {
                Assert.fail("FAIL: Expected error message but none was displayed.");
            }
//            else {
//            String actualError = loginPage.getErrorMessage();
//            Assert.assertTrue(actualError.contains(expectedMessage),
//                    "FAIL: Expected error '" + expectedMessage + "' but got '" + actualError + "'");
//        }
    }
	}
	*/
}

