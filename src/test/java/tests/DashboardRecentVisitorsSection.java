package tests;

import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.Dashboard;
import pages.OTPPage;
import pages.WelcomePage;

public class DashboardRecentVisitorsSection extends BaseClass {

    @Test
    public void scrollClickViewAllAndBack() throws InterruptedException {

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

        // ================= LOCATORS =================
        By recentVisitors = By.xpath("//android.widget.TextView[@resource-id=\"com.fliptree.lumimatrimony:id/title\" and @text=\"Recent Visitors\"]");

        By viewAllBtn = By.xpath("//android.widget.TextView[@text='View All']");

        // ================= STEP 1: SCROLL =================
        scrollUntilElementVisible(recentVisitors);

        // थोड़ा और scroll ताकि button center में आए
        scrollDown();
        Thread.sleep(1500);

        // ================= STEP 2: CLICK VIEW ALL =================
        try {
            WebElement viewAll = wait.until(ExpectedConditions.elementToBeClickable(viewAllBtn));
            viewAll.click();
        } catch (Exception e) {

            // 🔥 fallback: tap using coordinates
            WebElement viewAll = driver.findElement(viewAllBtn);
            tapElement(viewAll);
        }

        Thread.sleep(3000);

        // ================= STEP 3: SCROLL INSIDE =================
        scrollDownMultiple(3);
        scrollUpMultiple(3);

        // ================= STEP 4: BACK =================
        dashboard.RecentVisitorsViewAllBack();
    }

    // ================= SCROLL UNTIL ELEMENT =================
    public void scrollUntilElementVisible(By locator) {

        int maxScrolls = 7;

        for (int i = 0; i < maxScrolls; i++) {
            try {
                if (driver.findElement(locator).isDisplayed()) {
                    return;
                }
            } catch (Exception e) {}
            scrollDown();
        }

        throw new RuntimeException("Recent Visitors not found");
    }

    // ================= TAP USING COORDINATES =================
    public void tapElement(WebElement element) {

        int x = element.getLocation().getX() + element.getSize().getWidth() / 2;
        int y = element.getLocation().getY() + element.getSize().getHeight() / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));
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

    // ================= MULTIPLE SCROLL =================
    public void scrollDownMultiple(int times) throws InterruptedException {
        for (int i = 0; i < times; i++) {
            scrollDown();
            Thread.sleep(1500);
        }
    }

    public void scrollUpMultiple(int times) throws InterruptedException {
        for (int i = 0; i < times; i++) {
            scrollUp();
            Thread.sleep(1500);
        }
    }
}