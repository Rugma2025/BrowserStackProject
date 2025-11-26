package com.BrowserStack_Tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest{

 @Test(priority=1)
 public void verifySignIn() {
		lp.clickSignIn();
		Assert.assertTrue(lp.verifyLoginIsDisplayed());
		System.out.println("Login Page is opened for valid user");
	}
  @Test(priority=2)
  public void testValidUserLogin() {

	  
	  lp.doLogin("demouser");
	  Assert.assertTrue(lp.verifyLogoutIsDisplayed());
	  System.out.println("Login successful for valid user");
	  //if(lp.verifyLogoutIsDisplayed())

	  lp.clickLogout();
	  lp.clickSignIn();
	  
  }
  
  
  @Test(priority=3)
  public void testInvalidUser()
  {
	  lp.refreshPage();
	  lp.doLogin("rugma");
	  
	  Assert.assertEquals(lp.getInvalidUserErrorMessage(),"Invalid Username");
	  System.out.println("Login failed for invalid user.."+lp.getInvalidUserErrorMessage());
	  lp.refreshPage();
	  	    
  }
  
  @Test(priority=4)
  public void testEmptyUser()
  {
	  lp.refreshPage();
	  lp.clickLogin();
	  
	  Assert.assertEquals(lp.getInvalidUserErrorMessage(),"Invalid Username");
	  System.out.println("Login failed for empty user.."+lp.getInvalidUserErrorMessage());
  }
}
