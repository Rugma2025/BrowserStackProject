package com.BrowserStack_Pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	private WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	//signIn link
    @FindBy(id="signin") private WebElement signin;
    
    //username 
    @FindBy(id="username") private WebElement username;
    @FindBy(xpath="//input[@id='react-select-2-input']") WebElement usernameinput;
    
    //password
    @FindBy(id="password") private WebElement password;
    @FindBy(xpath="//div[@id='react-select-3-option-0-0']") WebElement passwordselect;
    
    //login button
    @FindBy(id="login-btn") private WebElement login;
    
    //logout button
    @FindBy(xpath="//span[text()='Logout']") private WebElement logout;
    
    //Invalid username text
    @FindBy(xpath="//h3[@class='api-error']") private WebElement errormsg;
    
    public void clickSignIn()
    {
    	signin.click();
    }
  /*  
    public void enterUsername(String un)
    {
    	username.click();
    	usernameinput.sendKeys(un);
    	usernameinput.sendKeys(Keys.ENTER);
   
    }
  */  
    public void doLogin(String un)
    {
    	username.click();
    	usernameinput.sendKeys(un);
    	usernameinput.sendKeys(Keys.ENTER);
    	
    	password.click();
    	passwordselect.click();
    	
    	login.click();
    	
    }
  /*  
    public void selectPassword()
    {
    	password.click();
    	passwordselect.click();
    }
    */
    
    public void clickLogin()
    {
    	login.click();
    }
    
    public void clickLogout() {
    	
     if(logout.isDisplayed())
     {
    	logout.click();
     }
    	
    }
    
    public boolean verifyLogoutIsDisplayed()
    {
    	return logout.isDisplayed();
    }
    
    public String getInvalidUserErrorMessage()
    {
    	return errormsg.getText();
    }
    
    public void refreshPage()
    {
    	driver.navigate().refresh();
    }
    
    public boolean verifyLoginIsDisplayed()
    {
    	return login.isDisplayed();
    }
    
    
	
	

}
