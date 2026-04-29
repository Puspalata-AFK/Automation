package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class PersnalDetailsPage {

AndroidDriver driver;
	
	//CONSTRUCTORS
	public PersnalDetailsPage(AndroidDriver driver)
	{
		//driver=d;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_profile_created_by\"]")WebElement ProfileCreater;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"Parent\"]")WebElement CreaterDropdown;
	
	//select dob
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_calender_view_iv\"]")WebElement DOB;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"android:id/date_picker_header_year\"]")WebElement year;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"android:id/text1\" and @text=\"2007\"]")WebElement selectYear;
	@FindBy(xpath="//android.view.View[@content-desc=\"01 April 2007\"]")WebElement MonthDate;
	@FindBy(xpath="//android.widget.Button[@resource-id=\"android:id/button1\"]")WebElement Ok;
	
	//select marital status
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_martial_status\"]")WebElement MaritalStatus;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"Single\"]")WebElement MaritalSatusDropdown;
	
	//Religion
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_religion\"]")WebElement Religion;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"Hindu\"]")WebElement religionDropdown;
	
	//Caste
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_caste\"]")WebElement caste;
	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"24 Manai Telugu Chettiar\"]")WebElement casteDropdown;
	
	//height
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_height\"]")WebElement height;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"132 cm / 4 ft 4 in\"]")WebElement weightDropdown;
	
	//birthstar
	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_birthstar\"]")WebElement birthStar;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"Aswathi / Ashwini\"]")WebElement birthstarDropdown;
	
	//job
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_job\"]")WebElement Job;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"Analyst\"]")WebElement jobdropdown;
	
	//education
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_education\"]")WebElement education;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"B.Pharm\"]")WebElement eduDropdown;
	
	//continue
	@FindBy(xpath = "//android.widget.Button[@resource-id=\"com.fliptree.lumimatrimony:id/guest_show_soulmate_btn\"]")WebElement continueBtn;
	 
	
	
	public void ProfileCreater() throws InterruptedException
	{
		ProfileCreater.click();
		Thread.sleep(2000);
		CreaterDropdown.click();
	}
	
	public void DOB()
	{
	DOB.click();
	year.click();
	selectYear.click();
	MonthDate.click();
	Ok.click();
	}
	
	public void maritalStatus()
	{
		MaritalStatus.click();
		MaritalSatusDropdown.click();
	}
	
	public void selectReligion()
	{
		Religion.click();
		religionDropdown.click();
	}
	
	public void selectCaste()
	{
		caste.click();
		casteDropdown.click();
	}
	
	public void selectHeight()
	{
		height.click();
		weightDropdown.click();
	}
	
	public void selectBirthstar()
	{
		birthStar.click();
		birthstarDropdown.click();
	}
	
	public void selectJob() {
		Job.click();
		jobdropdown.click();
	}
	
	public void selectEducation() {
		education.click();
		eduDropdown.click();
		
	}
	
	public void ClickContinue()
	{
	continueBtn.click();
	}
	
}
