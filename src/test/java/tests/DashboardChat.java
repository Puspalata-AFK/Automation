package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.Dashboard;
import pages.OTPPage;
import pages.WelcomePage;

public class DashboardChat extends BaseClass {

	@Test
	public void testChatFlow() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // Login
	    WelcomePage mobile = new WelcomePage(driver);
	    OTPPage otp = new OTPPage(driver);

	    mobile.clickallow();
	    mobile.entermobileNo("6372997707");
	    mobile.clickNext();
	    otp.clickSubmit();

	    // 👉 IMPORTANT: Click Chats tab
	    WebElement chatsTab = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//android.widget.FrameLayout[@content-desc='Chats']")));
	    chatsTab.click();

	    // Wait for chat list
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.id("com.fliptree.lumimatrimony:id/chat_inbox_recyclerview")));

	    // Click first chat
	    List<WebElement> chats = driver.findElements(
	        By.id("com.fliptree.lumimatrimony:id/tv_connected_container"));

	    System.out.println("Chat count: " + chats.size());

	    if (chats.size() == 0) {
	        throw new RuntimeException("No chats found");
	    }

	    chats.get(0).click();

	    // Send message
	    WebElement msgBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.id("com.fliptree.lumimatrimony:id/edit_gchat_message")));

	    msgBox.sendKeys("Hello");

	    WebElement sendBtn = wait.until(ExpectedConditions.elementToBeClickable(
	        By.id("com.fliptree.lumimatrimony:id/button_gchat_send")));

	    sendBtn.click();
	}
    }
