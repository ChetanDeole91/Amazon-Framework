package AmazonFramework.AmazonFramework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	    WebDriver driver;
	    By signInLink = By.xpath("//a[contains(@id,'nav-link-accountList')]");

	    public HomePage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void clickSignIn() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        wait.until(ExpectedConditions.elementToBeClickable(signInLink)).click();
	    }

	    public String getTitle() {
	        return driver.getTitle();
	    }
}
