package tests;

import org.testng.annotations.Test;

import Base.BaseClass;
import pages.Dashboard;
import pages.OTPPage;
import pages.Profiles;
import pages.Settings;
import pages.WelcomePage;

@Test
public class LoginAndLogout extends BaseClass {

	public void tests() throws InterruptedException
	{
		WelcomePage mobile=new WelcomePage(driver);
		OTPPage mobile1=new OTPPage(driver);
		Dashboard mobile2=new Dashboard(driver);
		Profiles mobile3=new Profiles(driver);
		Settings mobile4=new Settings(driver);
		
		//calling action method
		mobile.clickallow();
		mobile.entermobileNo("6372997707");
	    mobile.clickNext();
		Thread.sleep(3000);
		
		//otp page submit button
		mobile1.clickSubmit();
		Thread.sleep(5000);
		
		//CLICK ON PROFILE
		mobile2.ClickProfile();
		Thread.sleep(3000);
		//click on settings
		mobile3.clickSettings();
		
		//click on logout 
		mobile4.logout();
		
	}
}
