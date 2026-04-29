package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class WelcomePage {

	AndroidDriver driver;
	
	//CONSTRUCTORS
	public WelcomePage(AndroidDriver driver)
	{
		//driver=d;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	
	//LOCATORS
	@FindBy(xpath="//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]") 
	 WebElement allow;
	
	@FindBy(xpath="//android.widget.EditText[@resource-id=\"com.fliptree.lumimatrimony:id/et_mobile_number\"]")WebElement mobileNo;
	
	@FindBy(xpath="//android.widget.Button[@resource-id=\"com.fliptree.lumimatrimony:id/bt_join_now\"]")WebElement next;
	
	
	//ACTION METHODS
	public void clickallow()
	{
		allow.click();
	}
	
	public void entermobileNo(String mob)
	{
		mobileNo.sendKeys(mob);
	}
	
	public void clickNext()
	{
		next.click();
	}
	
	
}
