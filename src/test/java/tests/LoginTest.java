package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	  
  @Test
  public void verifyLogin() {
	  LoginPage loginPage = new LoginPage(driver);
	  DashboardPage dashboard = loginPage.userLogin("rohanpatil", "admin123");
	  Assert.assertTrue(dashboard.isUserLoggedIn());
	  
  }
  
  @Test
  public void VerifyLogout() {
	 LoginPage loginPage = new LoginPage(driver);
	 DashboardPage dashboard = loginPage.userLogin("rohanpatil", "admin123"); 
	 dashboard.userLogout();
  }
}
