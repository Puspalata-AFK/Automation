package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class UserNameANDMotherTonguePage {
	//CONSTRUCTORS
	public UserNameANDMotherTonguePage(AndroidDriver driver)
	{
		//driver=d;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	//NAME
	@FindBy(xpath = "//android.widget.EditText[@resource-id=\"com.fliptree.lumimatrimony:id/guest_i_am_et\"]")WebElement name; 
	
	//Gender
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_i_am_the_bride_iv_unselected\"]")WebElement gender;
	
	//Mother Tounge
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/guest_tv_mother_tongue\"]")WebElement motherTounge;
	
	//select MotherTouge
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"Malayalam\"]")WebElement Dropdown;
	
	//submit button
	@FindBy(xpath="//android.widget.Button[@resource-id=\"com.fliptree.lumimatrimony:id/bt_join_now\"]")WebElement Submit;
	
	public void EnterName(String mob)
	{
		name.sendKeys(mob);
	}
	
	public void SelectGender()
	{
		gender.click();
	}
	
	public void SelectMotherTounge()
	{
		motherTounge.click();
	}
	
	public void SelectDropdown()
	{
		Dropdown.click();
	}
	
	public void ClickSubmitBtn()
	{
		Submit.click();
	}
	
}
