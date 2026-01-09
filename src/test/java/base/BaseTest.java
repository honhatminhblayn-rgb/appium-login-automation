package base;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

import java.net.URL;
import java.util.concurrent.TimeUnit;

public class BaseTest {

    protected AndroidDriver<MobileElement> driver;

    @BeforeClass
    public void setUp() throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "Android Device");
        caps.setCapability("udid", "TN1319C940404");
        caps.setCapability("automationName", "UiAutomator1");

        caps.setCapability("appPackage", "jp.co.blayn.register");
        caps.setCapability("appActivity", ".MainActivity");

        caps.setCapability("noReset", true);
        caps.setCapability("dontStopAppOnReset", true);
        caps.setCapability("newCommandTimeout", 600);

        driver = new AndroidDriver<>(
                new URL("http://127.0.0.1:4723/wd/hub"),
                caps);

        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }

    @AfterClass
    public void tearDown() {
        // bật lại khi chạy full suite
        // if (driver != null) driver.quit();
    }
}
