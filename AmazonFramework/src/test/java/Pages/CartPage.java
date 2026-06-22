package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import base.ReusableMethods;

public class CartPage extends ReusableMethods {
	
	WebDriver driver;
	
	By products = By.xpath("//*[@class=\"a-size-medium a-spacing-none a-color-base a-text-normal\"]");
	By firstProduct =By.xpath("class=\"a-size-medium a-spacing-none a-color-base a-text-normal\"");
	By addToCartLocator = By.xpath("(//*[@id=\"add-to-cart-button\"])[2]");
	By checkOut= By.name("proceedToRetailCheckout");
	By cartPopUp = By.xpath("//*[@class=\"a-section attach-base-atc-success\"]");
	By cartButton = By.xpath("(//input[@type='submit'])[7]");
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void addProductToCart() {
		// Step 1: Click the first product
	    List<WebElement> productList = driver.findElements(products);
	    if (!productList.isEmpty()) {
	        productList.get(0).click();
	    }

	    // Step 2: Switch to product window
	    for (String window : driver.getWindowHandles()) {
	        driver.switchTo().window(window);
	    }

	    // Step 3: Robust Add to Cart handling
	    WebElement addBtn = waitForOptionalElement(addToCartLocator, 15);
	    if (addBtn == null) {
	        throw new RuntimeException("Add to Cart button not found");
	    }
	    scrollToElement(addToCartLocator);
	    addBtn.click();

	    // Step 4: Switch again if needed
	    for (String window : driver.getWindowHandles()) {
	        driver.switchTo().window(window);
	    }

	    // Step 5: Handle optional cart popup → click Cart button
	    WebElement cartBtn = waitForOptionalElement(cartButton, 10);
	    if (cartBtn != null) {
	        cartBtn.click();
	    }
        
	}
	
	
	public void selectProductCheckbox(String productName) {
	    // Locate the cart item row by product name
	    By productRow = By.xpath("//span[contains(text(),'" + productName + "')]/ancestor::div[contains(@class,'sc-list-item')]");

	    // Within that row, find the checkbox
	    By checkboxLocator = By.xpath("//span[contains(text(),'" + productName + "')]/ancestor::div[contains(@class,'sc-list-item')]//input[@type='checkbox']");

	    // Wait until checkbox is clickable
	    waitForElementToBeClickable(checkboxLocator);

	    WebElement checkbox = driver.findElement(checkboxLocator);

	    // Scroll into view
	    scrollToElement(checkboxLocator);

	    // Click safely (with JS fallback if intercepted)
	    try {
	        if (!checkbox.isSelected()) {
	            checkbox.click();
	        }
	    } catch (org.openqa.selenium.ElementClickInterceptedException e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
	    }
	}

	
	public void proceedToCheckout() {
	
		// Step 5: Proceed to checkout
        waitForElementToBeClickable(checkOut);
        scrollToElement(checkOut);
        driver.findElement(checkOut).click();
	}
}

