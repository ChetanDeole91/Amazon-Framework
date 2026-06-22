package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import base.ReusableMethods;

public class HomePage extends ReusableMethods {
	
	WebDriver driver;
	
	By searchBox = By.id("twotabsearchtextbox");
	By searchBtn = By.id("nav-search-submit-button");
	
	
	 public HomePage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void searchProduct(String product) {
		waitForElement(searchBox);
		driver.findElement(searchBox).sendKeys(product);
		driver.findElement(searchBtn).click();
	}

}
