package pages;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AgreementPage {

    private AndroidDriver<MobileElement> driver;
    private WebDriverWait wait;

    private By agreeBtn =
            By.id("jp.co.blayn.register:id/fragment_agreement_button_submit");

    public AgreementPage(AndroidDriver<MobileElement> driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 15);
    }

    public void clickAgree() {
        wait.until(ExpectedConditions.elementToBeClickable(agreeBtn)).click();
    }
}
