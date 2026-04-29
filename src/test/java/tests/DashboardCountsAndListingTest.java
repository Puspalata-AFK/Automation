package tests;

import org.testng.annotations.Test;

import Base.BaseClass;
import pages.Dashboard;
import pages.OTPPage;
import pages.WelcomePage;

@Test
public class DashboardCountsAndListingTest extends BaseClass {

    public void tests() throws InterruptedException {
    	
    	 WelcomePage mobile = new WelcomePage(driver);
         OTPPage mobile1 = new OTPPage(driver);
         Dashboard mobile2=new Dashboard(driver);

         // LOGIN FLOW
         mobile.clickallow();
         mobile.entermobileNo("6372997707");
         mobile.clickNext();

         Thread.sleep(3000);

         mobile1.clickSubmit();

         Thread.sleep(5000);
         
         mobile2.ClickFavorites();
         mobile2.ClickViewed();
         mobile2.Clickvisitors();
         mobile2.ClickCredits();

    }
}
