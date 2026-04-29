package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.DashboardHumburgerMenu;
import pages.OTPPage;
import pages.WelcomePage;

public class HumbergerMenuPartnerPreferences extends BaseClass {

    @Test
    public void testPartnerPreferences() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // ===================== OBJECT CREATION =====================
        WelcomePage mobile = new WelcomePage(driver);
        OTPPage otp = new OTPPage(driver);
        DashboardHumburgerMenu hm = new DashboardHumburgerMenu(driver);

        // ===================== LOGIN =====================
        mobile.clickallow();
        mobile.entermobileNo("6372997707");
        mobile.clickNext();
        otp.clickSubmit();
Thread.sleep(7000);
        // ===================== NAVIGATE =====================
        hm.HumbergerMenu();
        hm.PartnerPreference();


                // ===================== SELECT MARITAL STATUS =====================
                hm.clickMaritalStatus();

                // ===================== SELECT RELIGION =====================
                hm.clickReligion();

                // ===================== SELECT CASTE =====================
                hm.clickCaste();

                // ===================== SELECT BIRTH STAR =====================
                hm.clickBirthStarAny();

                // ===================== SELECT MOTHER TONGUE =====================
                hm.clickMotherTongue();

                // ===================== SELECT SEARCH RADIUS =====================
                hm.clickSearchRadius();

                // ===================== SELECT AGE RANGE =====================
                hm.clickAgeMin();
                hm.clickAgeMax();

                // ===================== SELECT HEIGHT RANGE =====================
                hm.clickHeightMin();
                hm.clickHeightMax();

                // ===================== SAVE =====================
                hm.clickSaveButton();
                System.out.println("Partner Preferences Saved Successfully!");

            }
        }