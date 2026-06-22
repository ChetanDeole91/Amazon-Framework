package Tests;

import org.testng.annotations.Test;

import Pages.LoginPage;
import base.BaseTest;

public class AmazonLoginTest extends BaseTest {
	
	@Test
	public void Login() {
		LoginPage login = new LoginPage(driver);
		login.login("chetandeole312@gmail.com", "ChetanD@312");
	}

}
