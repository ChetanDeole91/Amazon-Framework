package Tests;

import org.testng.annotations.Test;

import Pages.CartPage;
import Pages.HomePage;
import base.BaseTest;

public class AmazonTestSecond extends BaseTest {
	
	@Test(priority = 1)
	public void AddProductToCart() {
		
		HomePage home = new HomePage(driver);
		home.searchProduct("Laptop Bag");
		CartPage cart = new CartPage(driver);
		cart.addProductToCart();
	}
}
