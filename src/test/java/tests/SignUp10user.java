package tests;

	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

	import Base.BaseClass;
import pages.Dashboard;
import pages.OTPPage;
	import pages.PersnalDetailsPage;
	import pages.PhotoUploadPage;
import pages.Profiles;
import pages.Settings;
import pages.UserNameANDMotherTonguePage;
	import pages.WelcomePage;

	public class SignUp10user extends BaseClass {

	    // ✅ 10 users data
	    @DataProvider(name = "signupData")
	    public Object[][] getData() {
	        return new Object[][] {
	            {"9810800121", "Amit"},
	            {"2005792712", "Rahul"},
	            {"2005792713", "Priya"},
	            {"2005792714", "Neha"},
	            {"2005792715", "Ravi"},
	            {"2005792716", "Anjali"},
	            {"2005792717", "Kiran"},
	            {"2005792718", "Pooja"},
	            {"2005792719", "Vikas"},
	            {"2005792720", "Sneha"}
	        };
	    }

	    // ✅ Test will run 10 times automatically
	    @SuppressWarnings("deprecation")
		@Test(dataProvider = "signupData")
	    public void testSignInFlow(String mobileNo, String name) throws InterruptedException {

	        // 🔹 Object creation
	        WelcomePage mobile = new WelcomePage(driver);
	        OTPPage otpPage = new OTPPage(driver);
	        UserNameANDMotherTonguePage userPage = new UserNameANDMotherTonguePage(driver);
	        PersnalDetailsPage personalPage = new PersnalDetailsPage(driver);
	        PhotoUploadPage photoPage = new PhotoUploadPage(driver);
	        Dashboard mobile2=new Dashboard(driver);
			Profiles mobile3=new Profiles(driver);
			Settings mobile4=new Settings(driver);

	        // 🔹 Page 1 - Welcome
	       // mobile.clickallow();
	        mobile.entermobileNo(mobileNo);
	        mobile.clickNext();
	        Thread.sleep(3000);

	        // 🔹 Page 2 - OTP
	        otpPage.clickSubmit(); // assume auto OTP or test env
	        Thread.sleep(3000);

	        // 🔹 Page 3 - Basic Details
	        userPage.EnterName(name);
	        userPage.SelectGender();
	        userPage.SelectMotherTounge();
	        userPage.SelectDropdown();
	        userPage.ClickSubmitBtn();
	        Thread.sleep(3000);

	        // 🔹 Page 4 - Personal Details
	        personalPage.ProfileCreater();
	        personalPage.DOB();
	        personalPage.maritalStatus();
	        Thread.sleep(2000);
	        personalPage.selectReligion();
	        Thread.sleep(3000);
	        personalPage.selectCaste();
	        Thread.sleep(2000);
	        personalPage.selectHeight();

	        Thread.sleep(2000);

	        personalPage.selectBirthstar();
	        personalPage.selectJob();

	        Thread.sleep(2000);

	        personalPage.selectEducation();

	        Thread.sleep(2000);

	        personalPage.ClickContinue();

	        // 🔹 Page 5 - Photo Upload
	        Thread.sleep(4000);
	        photoPage.selectPhoto();
	        photoPage.selectLocation();
	        photoPage.ClickShowMyMatchesBtn();
	        Thread.sleep(6000);
	    	//CLICK ON PROFILE
			mobile2.ClickProfile();
			Thread.sleep(3000);
			//click on settings
			mobile3.clickSettings();
			
			//click on logout 
			mobile4.logout();
	    }
	}

