package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class PhotoUploadPage {
	public PhotoUploadPage(AndroidDriver driver)
	{
		//driver=d;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_default_placeholder\"]")WebElement photo;
	@FindBy(xpath="//android.widget.LinearLayout[@resource-id=\"com.fliptree.lumimatrimony:id/lytGalleryPick\"]/android.widget.ImageView")WebElement Gallary;
	@FindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.google.android.documentsui:id/icon_thumb\"])[1]")WebElement selectphoto;
	@FindBy(xpath="//android.widget.Button[@content-desc=\"Crop\"]")WebElement Clickphoto;
	
	
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_present_location\"]")WebElement loc;
	@FindBy(xpath="//android.widget.EditText[@resource-id=\"com.fliptree.lumimatrimony:id/et_search\"]")WebElement enterName;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_location_address\" and @text=\"Sassoon Marg, Somwar Peth, Pune, Pune District, Maharashtra, 411001, India\"]")WebElement selectLoc;
	
	@FindBy(xpath="//android.widget.Button[@resource-id=\"com.fliptree.lumimatrimony:id/guest_show_soulmate_btn\"]")WebElement showMyMatches;
	
	public void selectPhoto()
	{
		photo.click();
		Gallary.click();
		selectphoto.click();
		Clickphoto.click();
	}
	
	public void selectLocation() throws InterruptedException
	{
		loc.click();
		enterName.sendKeys("Pune");
		Thread.sleep(2000);
		selectLoc.click();
	}
	public void ClickShowMyMatchesBtn()
	{
		showMyMatches.click();
	}

}
