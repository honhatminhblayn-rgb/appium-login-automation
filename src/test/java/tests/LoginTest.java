package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AgreementPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginSuccess() {

        AgreementPage agreement = new AgreementPage(driver);
        LoginPage login = new LoginPage(driver);

        agreement.clickAgree();
        login.login("seko", "seko");

        Assert.assertEquals(
                driver.getCurrentPackage(),
                "jp.co.blayn.register"
        );
    }
}
