package com.BrowserStack_Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	protected WebDriver driver;
	
	public ProductPage(WebDriver driver)
	
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//title of all products
	@FindBy(xpath="//div[@class='shelf-container']//p[@class='shelf-item__title']") 
	        private List<WebElement> producttitles;
	
	
	public List<String> getAllProductTitles()
	{
		List<String> titles=new ArrayList<>();
		for(WebElement i: producttitles)
		{
			titles.add(i.getText());
		}
		return titles;
	}
	
	public int getAllProductsCount()
	{
		return producttitles.size();
	}

}
