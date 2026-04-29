package tests;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.Dashboard;
import pages.OTPPage;
import pages.WelcomePage;

public class DashboardNearByProfileListing extends BaseClass {

    @Test
    public void scrollClickAndNavigate() throws InterruptedException {

        WelcomePage welcome = new WelcomePage(driver);
        OTPPage otp = new OTPPage(driver);
        Dashboard dashboard = new Dashboard(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ================= LOGIN =================
        welcome.clickallow();
        welcome.entermobileNo("6372997707");
        welcome.clickNext();

        Thread.sleep(3000);

        otp.clickSubmit();

        Thread.sleep(5000);

        // ================= FIRST SCROLL =================
        scrollDownOnce();
        Thread.sleep(2000);

        // ================= CLICK VIEW ALL =================
        dashboard.ClickViewAll();
        System.out.println("Clicked on View All ✅");

        // ================= WAIT FOR SCREEN LOAD =================
        Thread.sleep(4000);

        // ================= SCROLL DOWN =================
        scrollDownOnce();
        Thread.sleep(1500);

        scrollDownOnce();
        Thread.sleep(1500);

        // ================= SCROLL UP =================
        scrollUpOnce();
        Thread.sleep(1500);

        scrollUpOnce();
        Thread.sleep(1500);

        System.out.println("Scroll down and up completed successfully ✅");

        // ================= BACK BUTTON CLICK =================
        try {

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.ImageView[@resource-id='com.fliptree.lumimatrimony:id/iv_back_arrow']")
            )).click();

            System.out.println("Clicked back arrow ✅");

        } catch (NoSuchElementException e) {
            System.out.println("Back button not found ❌");
        }

    }

    // ================= SCROLL DOWN =================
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

    // ================= SCROLL UP =================
    public void scrollUpOnce() {

        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.3);
        int endY = (int) (size.height * 0.8);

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