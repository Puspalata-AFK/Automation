package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Profiles {
	public Profiles(AndroidDriver driver)
	{
		//driver=d;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	    
	
	@FindBy(xpath="//android.widget.Button[@resource-id=\"com.fliptree.lumimatrimony:id/settings\"]")WebElement Setting;
	
	public void clickSettings()
	{
	 Setting.click();
	}
}