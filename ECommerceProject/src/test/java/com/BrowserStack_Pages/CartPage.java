package com.BrowserStack_Pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	
	private WebDriver driver;
	
	
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Add to cart buttons
	@FindBy(xpath="//div[@class='shelf-item__buy-btn']")
	       private List<WebElement> addtoCartbtns;
	
	//items added to cart
	@FindBy(xpath="//div[@class='float-cart__shelf-container']//div[@class='shelf-item']")
	       private List<WebElement> cartItems;
	
	//title of all products added to cart
	@FindBy(xpath="//div[@class='float-cart__shelf-container']//p[@class='title']")
	       private List<WebElement> cartProductTitles;
	
	//delete products in the cart
	@FindBy(xpath="//div[@class='float-cart__shelf-container']//div[@class='shelf-item__del']")
	       private List<WebElement> deleteItems;
	
	//close the cart
	@FindBy(xpath="//div[@class='float-cart__close-btn']")
	       private WebElement closeCartbtn;
	
	
	
	public void addItemToCart(int...indexes)
	{
	
		for(int index: indexes)
		{
			WebElement button=addtoCartbtns.get(index-1);
			
			((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block: 'center'});",button);
			
			new WebDriverWait(driver, Duration.ofSeconds(10))
	        .until(ExpectedConditions.elementToBeClickable(button));
			
			 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
			 	  
		}
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public int getNoOfCartItems()
	{
		return cartItems.size();
	}
	
	public List<String> cartItems()
	{
		
	List<String> titles=new ArrayList<>();
	
	
	for(WebElement i: cartProductTitles)
	{
			titles.add(i.getText());
	}
		 return titles;
	}
	
	
	
	public void deleteItems(int...indexes)
	{
		for(int index: indexes)
		{
		deleteItems.get(index-1).click();
		}
	}
	
	public void deleteAllItems()
	{
		for(WebElement i: deleteItems)
		{
			i.click();
		}
	}
	
	public void closeCart()
	{
		closeCartbtn.click();
	}
	
	

}
