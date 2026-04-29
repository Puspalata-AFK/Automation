package tests;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.Dashboard;
import pages.OTPPage;
import pages.WelcomePage;

@Test
public class DashboardNewMatchesViewAllScrollingTest extends BaseClass {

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
         
         mobile2. NewMatchesViewall();
         
         // 👉 SCROLL DOWN FULL DASHBOARD
         scrollDown(5);

         Thread.sleep(2000);

         // 👉 SCROLL UP BACK TO TOP
         scrollUp(5);
     }

     // ================= SCROLL DOWN =================
     public void scrollDown(int times) {

         Dimension size = driver.manage().window().getSize();

         int startX = size.width / 2;
         int startY = (int) (size.height * 0.8);
         int endY = (int) (size.height * 0.2);

         for (int i = 0; i < times; i++) {

             PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

             Sequence scroll = new Sequence(finger, 1);

             scroll.addAction(finger.createPointerMove(Duration.ZERO,
                     PointerInput.Origin.viewport(), startX, startY));

             scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

             scroll.addAction(finger.createPointerMove(Duration.ofMillis(700),
                     PointerInput.Origin.viewport(), startX, endY));

             scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

             driver.perform(Arrays.asList(scroll));
         }
     }

     // ================= SCROLL UP =================
     public void scrollUp(int times) {

         Dimension size = driver.manage().window().getSize();

         int startX = size.width / 2;
         int startY = (int) (size.height * 0.2);
         int endY = (int) (size.height * 0.8);

         for (int i = 0; i < times; i++) {

             PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

             Sequence scroll = new Sequence(finger, 1);

             scroll.addAction(finger.createPointerMove(Duration.ZERO,
                     PointerInput.Origin.viewport(), startX, startY));

             scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

             scroll.addAction(finger.createPointerMove(Duration.ofMillis(700),
                     PointerInput.Origin.viewport(), startX, endY));

             scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

             driver.perform(Arrays.asList(scroll));
         }
     }
         
}
