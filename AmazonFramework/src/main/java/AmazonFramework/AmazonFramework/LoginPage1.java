package AmazonFramework.AmazonFramework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.ReusableMethods;

public class LoginPage1 extends ReusableMethods {
	
	WebDriver driver;
	
	By emailFeild = By.id("ap_email_login");
	By signin = By.id("nav-link-accountList");
	By continueBtn = By.xpath("//*[@aria-labelledby=\"continue-announce\"]");
	By passwordField = By.id("ap_password");
	By signInBtn = By.xpath("//*[@aria-labelledby=\"auth-signin-button-announce\"]");
	//By errorMsg = By.xpath("//*[text()=\"Enter your password\"]");
	By errorMsg = By.xpath("//div[contains(@class,'a-alert-content')]//span | //div[contains(@class,'a-alert-content')]");

	
	public LoginPage1(WebDriver driver){
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void login(String email, String password) {
		waitForElement(signin);
		driver.findElement(signin).click();
		driver.findElement(emailFeild).clear();
		driver.findElement(emailFeild).sendKeys(email);
		driver.findElement(continueBtn).click();

		 if (!password.isEmpty()) {
	            driver.findElement(passwordField).sendKeys(password);
	            driver.findElement(signInBtn).click();
	        }
	    }
	
	   public String getErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText();
    }

	   public boolean isErrorMessageDisplayed() {
	        return !driver.findElements(errorMsg).isEmpty();
	    }
}
