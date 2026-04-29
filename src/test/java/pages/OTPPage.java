package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class OTPPage {

	AndroidDriver driver;
	
	//CONSTRUCTORS
	public OTPPage(AndroidDriver driver)
	{
		//driver=d;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	
	//Locator
	
	@FindBy(xpath="//android.widget.Button[@resource-id=\"com.fliptree.lumimatrimony:id/bt_verify_now\"]") WebElement submit;
	
	//Action methods 
	
	public void clickSubmit()
	{
		submit.click();
	}
}
