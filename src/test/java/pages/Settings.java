package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Settings {
	
	AndroidDriver driver;
	
	public Settings (AndroidDriver driver)
	{
		//driver=d;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	
@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_singout_user\"]")WebElement logout;
@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/signout_btn\"]")WebElement yesButton;


 public void logout() {
	 logout.click();
	 yesButton.click();
 }
	
	
	
	
}
