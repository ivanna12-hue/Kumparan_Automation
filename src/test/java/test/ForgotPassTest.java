package test;

import core.BaseTest;
import core.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.LoginPage;

public class ForgotPassTest extends BaseTest {

    @Test
    public void verifyForgotPasswordNavigation() {
        LoginPage login = new LoginPage(DriverManager.getDriver());

        login.clickForgotPasswordText();

        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("/forgot-password"),
                "User was NOT redirected to forgot password page.");
    }
}
