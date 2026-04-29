package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Dashboard {
	
	AndroidDriver driver;
	
	public Dashboard (AndroidDriver driver)
	{
		//driver=d;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_toolbar_profile_icon\"]")WebElement profile;
	
	@FindBy(xpath="(//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_count\"])[1]")WebElement fav;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement favBackArrow;
	
	
	@FindBy(xpath="(//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_count\"])[2]")WebElement viewed;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement viewedBackArrow;
	
	@FindBy(xpath="(//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_count\"])[3]")WebElement visitors;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement visitorsBackArrow;
	
	@FindBy(xpath="(//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_count\"])[4]")WebElement credits;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/cl_back\"]")WebElement creditsBackArrow;
	
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_view_all\"]")WebElement NewMatchesViewALL;
	
	//discover your matches by
	//loc
	@FindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_icon\"])[1]")WebElement Loc;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement BackLoc;
	
	//job
	@FindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_icon\"])[2]")WebElement job;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement Backjob;
	
	//education
	@FindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_icon\"])[3]")WebElement Education;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement backeducation;
	
	//interests
	@FindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_icon\"])[4]")WebElement Interests;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement backinterests;
	
	//near by profile view all
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_view_all\"]")WebElement NearByViewAll;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement NearByViewAllBack;
	
	//click Most view profiles section
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"Most Viewed Profiles\"]")WebElement MostViewedProfiles;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement MostViewedProfilesBack;
	
	//click Joined This Month section
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"Joined This Month\"]")WebElement JoinedThisMonth;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement  JoinedThisMonthback;
	
	//click Joined This Month section
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/text_value\" and @text=\"Joined This Week\"]")WebElement JoinedThisWeek;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement  JoinedThisWeekback;
	
	//click Joined This Month section
	//@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/title\" and @text=\"Recent Visitors\"]")WebElement RecentVisitors;
	@FindBy(xpath="//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/tv_view_all\"]")WebElement RecentVisitorsViewAll;
	@FindBy(xpath="//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/iv_back_arrow\"]")WebElement RecentVisitorsBack;
			
	
	//click on chat
	@FindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.fliptree.lumimatrimony:id/navigation_bar_item_icon_view\"])[4]")WebElement Chat;
	// Click on first chat
	@FindBy(xpath="//android.view.ViewGroup[@resource-id='com.fliptree.lumimatrimony:id/tv_connected_container']")
	WebElement ChatScreen;

	// Message input
	@FindBy(id="com.fliptree.lumimatrimony:id/edit_gchat_message")
	WebElement MessageInput;

	// Send button
	@FindBy(id="com.fliptree.lumimatrimony:id/button_gchat_send")
	WebElement SendBtn;
		
	public void ClickProfile()
	{
		profile.click();
	}
	
	public void ClickFavorites()
	{
		fav.click();
		favBackArrow.click();
	}
	
	public void ClickViewed()
	{
		viewed.click();
		viewedBackArrow.click();
	}
	
	public void Clickvisitors()
	{
		visitors.click();
		visitorsBackArrow.click();
	}
	
	public void ClickCredits()
	{
		credits.click();
		creditsBackArrow.click();
	}
	
	public void  NewMatchesViewall()
	{
		NewMatchesViewALL.click();
	}
	
	//discover your matches by
	public void Clickloc()
	{
		Loc.click();
		BackLoc.click();	}
	
	public void Clickjob()
	{
		job.click();
		Backjob.click();
	}
	
	public void Clickeducation()
	{
		Education.click();
		backeducation.click();
	}
	
	public void Clickinterests()
	{
		Interests.click();
		backinterests.click();
	}
	
	//near by profile section 
	public void ClickViewAll()
	{
		NearByViewAll.click();	
		//NearByViewAllBack.click();
     }
	
	public void ClickMostViewedProfiles()
	{
		MostViewedProfiles.click();
     }
	
	public void ClickMostViewedProfilesBack()
	{
		MostViewedProfilesBack.click();
     }
	
	public void ClickJoinedThisMonth()
	{
		JoinedThisMonth.click();
     }
	
	public void ClickJoinedThisMonthback()
	{
		JoinedThisMonthback.click();
     }
	public void ClickJoinedThisWeek()
	{
		JoinedThisWeek.click();
     }
	
	public void ClickJoinedThisWeekback()
	{
		JoinedThisWeekback.click();
     }
	
	public void RecentVisitorsViewAll() {
		RecentVisitorsViewAll.click();
	}
	
	public void RecentVisitorsViewAllBack()
	{
		RecentVisitorsBack.click();	
	}
	
	public void Chatpage(String chat)
	{
		Chat.click();
		ChatScreen.click();
		MessageInput.sendKeys(chat);
		SendBtn.click();;
	}
}