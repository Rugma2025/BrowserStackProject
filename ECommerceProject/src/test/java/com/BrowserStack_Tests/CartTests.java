package com.BrowserStack_Tests;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class CartTests extends BaseTest{
	
  @BeforeClass
  public void initialSetUp()
  {
	 lp.clickSignIn();
	 lp.doLogin("demouser");
	 System.out.println("Total no. of products available: "+pp.getAllProductsCount());
	 
  }
  @Test(priority=1)
  public void addSingleItemToCart() {
	  //Add 3rd product(iPhone 12 Pro Max) 
	  cartp.addItemToCart(3);
	  int count=cartp.getNoOfCartItems();
	  //Verify the cart count
	  Assert.assertEquals(count,1);
	  
	  System.out.println(count+" product is added to cart");
	  
	  //Verify the product title
	  Assert.assertTrue(cartp.cartItems().contains("iPhone 12 Pro Max"));
	  System.out.println(cartp.cartItems()+" is added to cart");
	  
			  	  
  }
  
  @Test(priority=2)
  public void deleteItemFromCart()
  {
	  int count1=cartp.getNoOfCartItems();
	  //delete first product from cart
	  System.out.println("No. of products before deletion: "+count1);
	  cartp.deleteItems(1);
	  int count2=cartp.getNoOfCartItems();
	   //Verify the count is reduced by 1
	  Assert.assertEquals(count2, 0);
	  System.out.println("Count after deletion: "+count2);
	  
	
	  cartp.closeCart();
  }
  @Test(priority=3)
  
  public void addMultipleItemsToCart()
  {
	  //Add 4 products
	  //1rst(iPhone 12),12th(Galaxy S20 Ultra),17th(Pixel 4),22nd(One Plus 8 Pro)
	  
		
	  
	  cartp.addItemToCart(1,12,17,22);
	  
	  int count=cartp.getNoOfCartItems();
	  
	  //verify cart count
      Assert.assertEquals(count,4);
	  System.out.println(count+" products are added to cart ");
	  
	  //verify title of products added to the cart
	  
	  Assert.assertTrue(cartp.cartItems().contains("iPhone 12"));
	  Assert.assertTrue(cartp.cartItems().contains("Galaxy S20 Ultra"));
	  Assert.assertTrue(cartp.cartItems().contains("Pixel 4"));
	  Assert.assertTrue(cartp.cartItems().contains("One Plus 8 Pro"));
	  
	  System.out.println(cartp.cartItems());
  }
}
