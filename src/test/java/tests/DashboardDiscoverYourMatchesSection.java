package tests;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.Dashboard;
import pages.OTPPage;
import pages.WelcomePage;

public class DashboardDiscoverYourMatchesSection extends BaseClass {

    @Test
    public void scrollThenClickNearbyProfiles() throws InterruptedException {

        WelcomePage welcome = new WelcomePage(driver);
        OTPPage otp = new OTPPage(driver);
        Dashboard dashboard = new Dashboard(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ================= LOCATOR =================
        By nearbyProfiles = By.xpath(
            "//android.widget.TextView[@resource-id='com.fliptree.lumimatrimony:id/title' and @text='Nearby Profiles']"
        );

        // ================= LOGIN =================
        welcome.clickallow();
        welcome.entermobileNo("6372997707");
        welcome.clickNext();

        Thread.sleep(3000);

        otp.clickSubmit();

        Thread.sleep(5000);

        // ================= SCROLL UNTIL FOUND =================
        boolean found = false;

        for (int i = 0; i < 8; i++) {

            try {
                if (driver.findElement(nearbyProfiles).isDisplayed()) {
                    System.out.println("Nearby Profiles FOUND ✅");
                    found = true;
                    break;
                }
            } catch (NoSuchElementException e) {
                scrollDownOnce();
            }
        }

        Assert.assertTrue(found, "Nearby Profiles section is NOT visible");

        // ================= CLICK AFTER SCROLL =================
      
       Thread.sleep(5000);
        dashboard.Clickloc();
        dashboard.Clickjob();
        dashboard.Clickeducation();
        dashboard.Clickinterests();

        System.out.println("Clicked on Nearby Profiles section ✅");
    }

    // ================= SCROLL METHOD =================
    public void scrollDownOnce() {

        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.3);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), startX, startY));

        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700),
                PointerInput.Origin.viewport(), startX, endY));

        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(swipe));
    }
}