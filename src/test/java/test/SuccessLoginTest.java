package test;

import core.BaseTest;
import core.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.LoginPage;

public class SuccessLoginTest extends BaseTest {

    @Test
    public void verifySuccessLoginTest() {
        LoginPage login = new LoginPage(DriverManager.getDriver());

        login.login("valid@example.com", "passvalid");

        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("/dashboard"),
                "User was not redirected to dashboard after login.");
    }
}
