package Com.DemoWebShop_Testscripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.DemoWebShop_POM.Addnewaddresses_page;
import com.DemoWebShop_POM.AddressesPage;
import com.DemoWebShop_genericutility.basetest;

public class TC001_VerifyUserIsAbleToAddAddressOrNot_Test extends basetest {
	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException
	{System.out.println("add address");
		Webdriverutility.javascriptscrolltillelement(driver, homepage.getAddresslink());
		homepage.getAddresslink().click();
		
		AddressesPage addresspage=new AddressesPage(driver);
		Webdriverutility.javascriptscrolltillelement(driver, addresspage.getAddnewbutton());
		addresspage.getAddnewbutton().click();
		Addnewaddresses_page newaddresspage=new Addnewaddresses_page(driver);
		newaddresspage.getFirstnametextfield().sendKeys(utility.readdatafromexcelfile("Sheet1", 1, 0));
		
		newaddresspage.getLastnametextfield().sendKeys(utility.readdatafromexcelfile("Sheet1", 1, 1));
		newaddresspage.getEmailtextfield().sendKeys(utility.readdatafromexcelfile("Sheet1", 1, 2));
		Webdriverutility.selectbyvisibletext(newaddresspage.getCountrydropdown(),utility.readdatafromexcelfile("Sheet1", 1, 3));
		newaddresspage.getCitytextfield().sendKeys(utility.readdatafromexcelfile("Sheet1", 1, 4));
		newaddresspage.getAddress1textfield().sendKeys(utility.readdatafromexcelfile("Sheet1", 1, 5));
		newaddresspage.getZippostalcodetextfield().sendKeys(utility.readdatafromexcelfile("Sheet1", 1, 6));
		newaddresspage.getPhonenumbertextfield().sendKeys(utility.readdatafromexcelfile("Sheet1", 1, 7));
		newaddresspage.getSavebutton().click();
		Thread.sleep(3000);
		Webdriverutility.webpagescreenshot(driver);
	}

}
