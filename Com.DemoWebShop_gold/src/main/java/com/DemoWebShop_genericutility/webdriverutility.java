package com.DemoWebShop_genericutility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class webdriverutility {
	public void webpagescreenshot(WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(frameworkconstants.screenshotpath);
		FileHandler.copy(temp, dest);
	}

	public void webelementscreenshot(WebElement element) throws IOException {
		File temp = element.getScreenshotAs(OutputType.FILE);
		File dest = new File(frameworkconstants.screenshotpath);
		FileHandler.copy(temp, dest);

	}

	public void selectbyvisibletext(WebElement dropdownaddress, String text) {
		Select sel = new Select(dropdownaddress);
		sel.selectByVisibleText(text);

	}

	public void javascriptscrolltillelement(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);

	}

	public void javascriptclick(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);

	}
	public void SwitchToAlertAccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}

}
