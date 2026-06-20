package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {
	public Login_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(id="Email")
	private WebElement Emailtextfield;
	@FindBy(id="Password")
	private WebElement Passwordtextfield;
	@FindBy(xpath="//input[@value='Log in']")
	private WebElement LoginTextField;
	public WebElement getEmailtextfield() {
		return Emailtextfield;
	}
	public WebElement getPasswordtextfield() {
		return Passwordtextfield;
	}
	public WebElement getLoginTextField() {
		return LoginTextField;
	}

}
