package tests;

import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.Dashboard;
import pages.OTPPage;
import pages.WelcomePage;

public class DashboardJoinedThisWeek extends BaseClass {

    @Test
    public void scrollSwipeTillJoinedThisWeek() throws InterruptedException {

        WelcomePage welcome = new WelcomePage(driver);
        OTPPage otp = new OTPPage(driver);
        Dashboard dashboard = new Dashboard(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // ================= LOGIN =================
        welcome.clickallow();
        welcome.entermobileNo("6372997707");
        welcome.clickNext();

        Thread.sleep(3000);
        otp.clickSubmit();
        Thread.sleep(5000);

        // ================= STEP 1: SCROLL TILL MOST VIEWED =================
        By mostViewed = By.xpath("//android.widget.TextView[@text='Most Viewed Profiles']");
        scrollUntilElementVisible(mostViewed);

        Thread.sleep(2000);

        // ================= STEP 2: SWIPE TILL JOINED THIS WEEK =================
        By joinedThisWeek = By.xpath("//android.widget.TextView[@text='Joined This Week']");
        swipeUntilElementVisible(joinedThisWeek);

        // ================= CLICK =================
        dashboard.ClickJoinedThisWeek();

        Thread.sleep(3000);

        // ================= SCROLL INSIDE PAGE =================
        scrollDownMultiple(3);
        scrollUpMultiple(3);

        // ================= GO BACK =================
        dashboard.ClickJoinedThisWeekback();
    }

    // ================= SCROLL UNTIL ELEMENT =================
    public void scrollUntilElementVisible(By locator) {

        int maxScrolls = 6;

        for (int i = 0; i < maxScrolls; i++) {
            try {
                if (driver.findElement(locator).isDisplayed()) {
                    return;
                }
            } catch (Exception e) {
                // ignore
            }
            scrollDown();
        }

        throw new RuntimeException("Element not found after scrolling");
    }

    // ================= SWIPE UNTIL ELEMENT =================
    public void swipeUntilElementVisible(By locator) {

        int maxSwipes = 6;

        for (int i = 0; i < maxSwipes; i++) {
            try {
                if (driver.findElement(locator).isDisplayed()) {
                    return;
                }
            } catch (Exception e) {
                // ignore
            }
            swipeLeft();
        }

        throw new RuntimeException("Joined This Week not found after swiping");
    }

    // ================= SWIPE LEFT =================
    public void swipeLeft() {

        Dimension size = driver.manage().window().getSize();

        int startX = (int) (size.width * 0.8);
        int endX = (int) (size.width * 0.2);

        // 👇 important: swipe on button row area
        int y = (int) (size.height * 0.65);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    // ================= SCROLL DOWN =================
    public void scrollDown() {

        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.7);
        int endY = (int) (size.height * 0.3);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    // ================= SCROLL UP =================
    public void scrollUp() {

        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.3);
        int endY = (int) (size.height * 0.7);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    // ================= MULTIPLE SCROLL DOWN =================
    public void scrollDownMultiple(int times) throws InterruptedException {
        for (int i = 0; i < times; i++) {
            scrollDown();
            Thread.sleep(1500);
        }
    }

    // ================= MULTIPLE SCROLL UP =================
    public void scrollUpMultiple(int times) throws InterruptedException {
        for (int i = 0; i < times; i++) {
            scrollUp();
            Thread.sleep(1500);
        }
    }
}