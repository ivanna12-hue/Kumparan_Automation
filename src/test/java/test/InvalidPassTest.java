package test;

import core.BaseTest;
import core.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.LoginPage;

public class InvalidPassTest extends BaseTest {

    @Test
    public void verifyInvalidPassTest() {
        LoginPage login = new LoginPage(DriverManager.getDriver());

        login.login("valid@example.com", "passvld");

        Assert.assertTrue(login.errorDisplayed(),
                "Error message was NOT displayed for invalid password.");
    }
}
