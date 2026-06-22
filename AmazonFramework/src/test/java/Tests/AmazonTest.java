package Tests;

import org.testng.annotations.Test;

import Pages.CartPage;
import Pages.HomePage;
import Pages.LoginPage;
import base.BaseTest;

public class AmazonTest extends BaseTest{
	
	@Test(priority = 1)
	public void loginTest() {
		LoginPage loginp = new LoginPage(driver);
		loginp.login("Chetandeole312@gmail.com", "ChetanD@312");
	}
	
	@Test(priority = 2)
	public void searchProductTest() {
		HomePage home = new HomePage(driver);
		home.searchProduct("iPhone 16");
	}
	@Test(priority = 3, dependsOnMethods = "searchProductTest")
	public void addToCartTest() throws InterruptedException {
		CartPage cart = new CartPage(driver);
		cart.addProductToCart();
	}
	
	@Test(priority = 4, dependsOnMethods = "addToCartTest")
	public void checkOutTest() {
		CartPage cart = new CartPage(driver);
		//cart.selectProductCheckbox("iPhone 16e");
		cart.proceedToCheckout();
	}
//
}
