package Com.DemoWebShop_Testscripts;

import java.io.IOException;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import com.DemoWebShop_POM.AddressesPage;
import com.DemoWebShop_genericutility.basetest;

public class TC002_VerifyUserIsAbleToDeleteAddressOrNot_Test extends basetest {
	@Test
	public void deleteaddress() throws IOException, InterruptedException
	{
		System.out.println("delete address");
		Webdriverutility.javascriptscrolltillelement(driver, homepage.getAddresslink());
		homepage.getAddresslink().click();
		AddressesPage addresspage=new AddressesPage(driver);
		addresspage.getDeletebutton().click();
		wait.until(ExpectedConditions.alertIsPresent());
		Webdriverutility.SwitchToAlertAccept(driver);
		Thread.sleep(3000);
		Webdriverutility.webpagescreenshot(driver);
		
	}
	

}
