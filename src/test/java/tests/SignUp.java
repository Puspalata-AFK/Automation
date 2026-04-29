package tests;

import org.testng.annotations.Test;

import Base.BaseClass;
import pages.OTPPage;
import pages.PersnalDetailsPage;
import pages.PhotoUploadPage;
import pages.UserNameANDMotherTonguePage;
import pages.WelcomePage;


public class SignUp extends BaseClass {

	@Test
	public void testSignInFlow() throws InterruptedException
	{
		//object creation
		WelcomePage mobile=new WelcomePage(driver);
		OTPPage mobile1=new OTPPage(driver);
		UserNameANDMotherTonguePage mobile2=new UserNameANDMotherTonguePage(driver);
		PersnalDetailsPage mobile3=new PersnalDetailsPage(driver);
		PhotoUploadPage mobile4=new PhotoUploadPage(driver);
		
		//calling action method
		mobile.clickallow();
		mobile.entermobileNo("9001792717");
	    mobile.clickNext();
		Thread.sleep(3000);
		
		//otp page submit button
		mobile1.clickSubmit();
		Thread.sleep(3000);
		
		//UserNameANDMotherTongue page
		mobile2.EnterName("nikita");
		mobile2.SelectGender();
		mobile2.SelectMotherTounge();
		mobile2.SelectDropdown();
		mobile2.ClickSubmitBtn();
		Thread.sleep(7000);
		
		//persnal details page
		mobile3.ProfileCreater();
		mobile3.DOB();
		mobile3.maritalStatus();
		mobile3.selectReligion();
		mobile3.selectCaste();
		mobile3.selectHeight();
	
		Thread.sleep(2000);
		
		mobile3.selectBirthstar();
		mobile3.selectJob();
		mobile3.selectEducation();
		mobile3.ClickContinue();
		
		//PHOTO UPLOAD PAGE
		Thread.sleep(4000);
		mobile4.selectPhoto();
		mobile4.selectLocation();
		mobile4.ClickShowMyMatchesBtn();
	}
	
}