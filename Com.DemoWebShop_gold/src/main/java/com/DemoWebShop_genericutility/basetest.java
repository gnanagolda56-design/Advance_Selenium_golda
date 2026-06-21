package com.DemoWebShop_genericutility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.DemoWebShop_POM.Home_Page;
import com.DemoWebShop_POM.Login_Page;
import com.DemoWebShop_POM.Welcome_Page;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class basetest {
	public WebDriver driver;
	public static WebDriver sdriver;
	public ExtentSparkReporter spark;
	public ExtentReports reports;
	public ExtentTest test;
	public fileutility utility = new fileutility();
	public Welcome_Page welcomepage;
	public Login_Page loginpage;
	public Home_Page homepage;
	public webdriverutility Webdriverutility = new webdriverutility();
	public WebDriverWait wait;

	@BeforeSuite
	public void beforesuite() {
		System.out.println("before suite---database connection");
	}

	@BeforeTest
	public void beforetest() {
		System.out.println("before test---report generation");
		spark = new ExtentSparkReporter(frameworkconstants.extentreportpath);
		reports = new ExtentReports();
		reports.attachReporter(spark);
		test = reports.createTest("demowebshop address module");
	}

	@BeforeClass
	public void beforeclass() throws IOException

	{
		System.out.println("before class---browser setup");
		//String browser = utility.readdatafrompropertyfile("browsername");
		//String url = utility.readdatafrompropertyfile("url");
		String browser = System.getProperty("BrowserName");
		String url = System.getProperty("BaseUrl");
		if (browser.equalsIgnoreCase("chrome")) {
			System.out.println("chrome browser");
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			System.out.println("edge browser");
			driver = new EdgeDriver();

		} else if (browser.equalsIgnoreCase("firefox")) {
			System.out.println("firefox browser");
			driver = new FirefoxDriver();
		} else {
			System.out.println("invalid browser");
		}
		wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		sdriver = driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}

	@BeforeMethod
	public void beforemethod() throws IOException {
		System.out.println("before method---login to application");
		welcomepage = new Welcome_Page(driver);
		welcomepage.getLogintextfield().click();
		loginpage = new Login_Page(driver);
		loginpage.getEmailtextfield().sendKeys(utility.readdatafrompropertyfile("username"));
		loginpage.getPasswordtextfield().sendKeys(utility.readdatafrompropertyfile("password"));
		loginpage.getLoginTextField().click();
		homepage = new Home_Page(driver);
	}

	@AfterMethod
	public void aftermethod() throws InterruptedException {
		System.out.println("after method---logout application");
		Thread.sleep(3000);
		homepage.getLogoutbutton().click();
	}

	@AfterClass
	public void afterclass() throws InterruptedException {
		System.out.println("after class ---report connection");
		Thread.sleep(3000);
		driver.quit();
	}

	@AfterTest
	public void aftertest() {
		System.out.println("after test --- close browser ");
		reports.flush();
	}

	@AfterSuite
	public void aftersuite()

	{
		System.out.println("after suite---database disconnection");

	}

}
