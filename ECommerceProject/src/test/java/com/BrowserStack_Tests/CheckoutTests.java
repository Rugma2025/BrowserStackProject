package com.BrowserStack_Tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest{
	
	
 @BeforeClass
 public void initialSetUp()
 {
	 lp.clickSignIn();
	 lp.doLogin("demouser");
	 //lp.clickLogin();
	 
 }
	
  @Test
  public void testOrderPlacementWithValidDetails()
  {
	  cartp.addItemToCart(7,10,11);
	  
	  Assert.assertTrue(checkp.isCheckOutVisible());
	  checkp.clickCheckout();
	  
	  checkp.getProductTitles_OrderSummary();
	  int totalProducts=checkp.noOfProducts_OrderSummary();
	  Assert.assertEquals(totalProducts,3);
	  
	  checkp.submitShippingDetails("Rachel", "S", "Chennai", "TN", "600003");
	  
	  String confmsg=checkp.getConfirmationMessage();
	  Assert.assertEquals(confmsg,"Your Order has been successfully placed.");
	  System.out.println("For Valid details "+confmsg);
  }
  
  @Test
  public void testCheckoutFlowWithEmptyCart()
  {
	  cartp.addItemToCart(2);
	  
	  cartp.deleteAllItems();
	  Assert.assertFalse(checkp.isCheckOutVisible());
	  
	  
  }
}
