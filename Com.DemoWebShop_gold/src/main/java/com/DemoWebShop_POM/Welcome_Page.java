package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Welcome_Page {
	public Welcome_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(partialLinkText="Log in")
	private WebElement Logintextfield;
	public WebElement getLogintextfield() {
		return Logintextfield;
	}

}
