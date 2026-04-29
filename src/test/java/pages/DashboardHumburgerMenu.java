package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class DashboardHumburgerMenu {
	
	AndroidDriver driver;
	
	public DashboardHumburgerMenu(AndroidDriver driver)
	{
		//driver=d;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_toolbar_menu\"]") WebElement HumbergerMenu;
	@FindBy(xpath="//android.widget.TextView[@text=\"Partner Preferences\"]") WebElement PartnerPreference;
	
	// ===================== LOCATORS =====================

	// Navigation
	@FindBy(xpath = "//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")
	WebElement BackArrow;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_label_title\"]")
	WebElement PartnerPreferencesTitle;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_clear_all\"]")
	WebElement ResetButton;

	// Basic Details
	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_marital_status\"]")
	WebElement MaritalStatus;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_marital_status_value\"]")
	WebElement MaritalStatusValue;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_religion\"]")
	WebElement Religion;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_religion_value\"]")
	WebElement ReligionValue;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_caste\"]")
	WebElement Caste;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_caste_value\"]")
	WebElement CasteValue;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_birthstar\"]")
	WebElement BirthStar;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_birthstar_any\"]")
	WebElement BirthStarAny;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_languages\"]")
	WebElement MotherTongue;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_languages_value\"]")
	WebElement MotherTongueValue;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_job_location\"]")
	WebElement Location;

	// Location Section
	@FindBy(xpath = "//android.view.ViewGroup[@resource-id=\"com.fliptree.lumimatrimony:id/search_km_by_radius_location_container\"]")
	WebElement SearchRadiusContainer;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/search_radius_text\"]")
	WebElement SearchRadiusLabel;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/km_text\"]")
	WebElement SearchRadiusValue;

	@FindBy(xpath = "//android.view.ViewGroup[@resource-id=\"com.fliptree.lumimatrimony:id/add_new_location_container\"]")
	WebElement AddNewLocationContainer;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/add_new_text\"]")
	WebElement AddNewLocation;

	// Age & Height
	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_age\"]")
	WebElement Age;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/label_age_min_hint\"]")
	WebElement AgeFromLabel;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/label_age_min\"]")
	WebElement AgeMinValue;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/label_age_max_hint\"]")
	WebElement AgeToLabel;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/label_age_max\"]")
	WebElement AgeMaxValue;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_Height\"]")
	WebElement Height;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/label_height_min_hint\"]")
	WebElement HeightFromLabel;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/label_height_min\"]")
	WebElement HeightMinValue;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/label_height_max_hint\"]")
	WebElement HeightToLabel;

	@FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/label_height_max\"]")
	WebElement HeightMaxValue;

	// Save Button
	@FindBy(xpath = "//android.widget.Button[@resource-id=\"com.fliptree.lumimatrimony:id/bt_continue\"]")
	WebElement SaveButton;


	// ===================== ACTIONS =====================
	
	public void HumbergerMenu() {
		HumbergerMenu.click();
	}
	public void PartnerPreference() {
		PartnerPreference.click();
	}

	public void clickBackArrow() {
	    BackArrow.click();
	}

	public void clickResetButton() {
	    ResetButton.click();
	}

	public void clickMaritalStatus() {
	    MaritalStatus.click();
	}

	public void clickReligion() {
	    Religion.click();
	}

	public void clickCaste() {
	    Caste.click();
	}

	public void clickBirthStar() {
	    BirthStar.click();
	}

	public void clickBirthStarAny() {
	    BirthStarAny.click();
	}

	public void clickMotherTongue() {
	    MotherTongue.click();
	}

	public void clickLocation() {
	    Location.click();
	}

	public void clickSearchRadius() {
	    SearchRadiusContainer.click();
	}

	public void clickAddNewLocation() {
	    AddNewLocationContainer.click();
	}

	public void clickAgeMin() {
	    AgeMinValue.click();
	}

	public void clickAgeMax() {
	    AgeMaxValue.click();
	}

	public void clickHeightMin() {
	    HeightMinValue.click();
	}

	public void clickHeightMax() {
	    HeightMaxValue.click();
	}

	public void clickSaveButton() {
	    SaveButton.click();
	}

	
}