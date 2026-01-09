package pages;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage {

    private AndroidDriver<MobileElement> driver;

    private By username =
            By.id("jp.co.blayn.register:id/login_nm");

    private By password =
            By.id("jp.co.blayn.register:id/login_pw");

    private By loginBtn =
            By.id("jp.co.blayn.register:id/commit");

    public LoginPage(AndroidDriver<MobileElement> driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
}
