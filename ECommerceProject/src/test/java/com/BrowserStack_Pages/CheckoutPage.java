package com.BrowserStack_Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	
	public WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	//button(Checkout/ContinueShopping)
	@FindBy(xpath="//div[@class='buy-btn']") 
	private WebElement btn;
	
	
	
	//Shipping address
	//firstName
	@FindBy(id="firstNameInput") private WebElement firstname;
	
	//LastName
	@FindBy(id="lastNameInput") private WebElement lastname;
	
	//Address
	@FindBy(id="addressLine1Input") private WebElement address;
	
	//State
	@FindBy(id="provinceInput") private WebElement state;
	
	//Postal Code
	@FindBy(xpath="//input[@autocomplete='postal-code']")
	private WebElement postalcode;
	
	//Submit
	@FindBy(id="checkout-shipping-continue") 
	private WebElement submit;
	
	//Title of products in order summary
	@FindBy(xpath="//ul[@class='productList']//h5")
	private List<WebElement> titles;
	
	//Confirmation message after placing order
	@FindBy(id="confirmation-message") private WebElement msg;
	
	
	public void clickCheckout()
	{
		btn.click();
	}
	
	public void submitShippingDetails(String firstn,String lastn,
			 String addr,String st,String code)
	{
		//firstname
		firstname.sendKeys(firstn);
		
		//lastname
		lastname.sendKeys(lastn);
		
		//address
		address.sendKeys(addr);
		
		//State/Province
		state.sendKeys(st);
		
		//Postal Code
		postalcode.sendKeys(code);
		
		//Submit
		submit.click();
		
		
	}
	
	public List<String> getProductTitles_OrderSummary()
	{
		List<String> phTitles = new ArrayList<>();
		for(WebElement i: titles)
		{
			
			phTitles.add(i.getText());
		}
		return phTitles;
	}
	
	public int noOfProducts_OrderSummary()
	{
		return titles.size();
	}
	
	public boolean isCheckOutVisible()
	{
		
		
		 if(btn.getText().contains("CHECKOUT"))
		 
		 {
			
			return true;
		 }
		 
		 
		 else if(btn.getText().contains("CONTINUE SHOPPING"))
		 {
			 System.out.println("For empty carts, Checkout button is not displayed.."
			 		+ "Continue Shopping is displayed");
			 return false;
		 }
		  return false;
		
		
	}
	
	public String getConfirmationMessage()
	{
		return msg.getText();
	}
}
