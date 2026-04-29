package Base;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import io.appium.java_client.android.AndroidDriver;

public class BaseClass {
	
	public AndroidDriver driver;
	
	@BeforeTest
	public void setup() throws MalformedURLException, InterruptedException, URISyntaxException
	{
		DesiredCapabilities capabilities=new DesiredCapabilities();
		
		//W3c standard capabilities
		capabilities.setCapability("platformName","Android");
		
		//Appium.specific capabilities (prefixed with 'appium:')
		
		capabilities.setCapability("appium:deviceName","R5CY52K7NJK");
		capabilities.setCapability("appium:automationName","UiAutomator2");
		capabilities.setCapability("appium:platformVersion","16");
		capabilities.setCapability("appium:appPackage","com.fliptree.lumimatrimony");
		capabilities.setCapability("appium:appActivity","com.fliptree.lumimatrimony/.view.splash.SplashActivity");
		
		
		URI uri = URI.create("http://127.0.0.1:4723/");
		URL url = uri.toURL();
		
		driver=new AndroidDriver(url,capabilities);
		Thread.sleep(5000);
		
		}

	
	//@AfterTest
	//public void teardown()
	{
		//driver.quit();
	}

}
