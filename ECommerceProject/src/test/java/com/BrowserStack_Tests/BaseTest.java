package com.BrowserStack_Tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import com.BrowserStack_Pages.CartPage;
import com.BrowserStack_Pages.CheckoutPage;
import com.BrowserStack_Pages.LoginPage;
import com.BrowserStack_Pages.ProductPage;

public class BaseTest {
	public WebDriver driver;
	public LoginPage lp;
	public ProductPage pp;
	public CartPage cartp;
	public CheckoutPage checkp;
	
	
	@BeforeClass
	public void setUp()
	{
		  driver=new ChromeDriver();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().window().maximize();
		  
		  driver.get("https://bstackdemo.com/");
		  
		  lp=new LoginPage(driver);
		  pp=new ProductPage(driver);
		  cartp=new CartPage(driver);
		  checkp=new CheckoutPage(driver);
	}
	 
	@AfterClass
	 public void tearDown()
	 {
		 driver.close();
	 }

}
