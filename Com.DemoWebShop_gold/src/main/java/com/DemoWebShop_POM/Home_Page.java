package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page {
	public Home_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(partialLinkText="Log out")
	private WebElement Logoutbutton;
	@FindBy(partialLinkText="Addresses")
	private WebElement  addresslink;
	public WebElement getLogoutbutton() {
		return Logoutbutton;
	}
	public WebElement getAddresslink() {
		return addresslink;
	}

}
