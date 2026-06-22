package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import base.ReusableMethods;

public class LoginPage extends ReusableMethods {
	
	WebDriver driver;
	
	By signin = By.id("nav-link-accountList");
	By email = By.id("ap_email_login");
	By continueBtn = By.xpath("//*[@aria-labelledby=\"continue-announce\"]");
	By password = By.id("ap_password");
	By signinBtn = By.xpath("//*[@aria-labelledby=\"auth-signin-button-announce\"]");
	By forgotPassword = By.id("auth-fpp-link-bottom");
	By continuefgt= By.id("continue");
	By Code = By.id("input-box-otp");
	By SubmitCode = By.id("cvf-submit-otp-button");
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	} 
	
	public void login(String Username, String Password) {
		
		waitForElement(signin);
		driver.findElement(signin).click();
		waitForElement(email);
		driver.findElement(email).sendKeys(Username);
		waitForElementToBeClickable(continueBtn);
		driver.findElement(continueBtn).click();
		waitForElement(password);
		driver.findElement(password).sendKeys(Password);
		driver.findElement(signinBtn).click();
	}
	
	public void forgotPassword(String UserName, String code) {
		driver.findElement(signin).click();
		driver.findElement(email).sendKeys(UserName);
		driver.findElement(continueBtn).click();
		driver.findElement(forgotPassword).click();
		driver.findElement(continuefgt).click();
		driver.findElement(Code).sendKeys(code);
		driver.findElement(SubmitCode).click();
	}

}
