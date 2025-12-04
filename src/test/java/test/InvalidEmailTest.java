package test;

import core.BaseTest;
import core.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.LoginPage;

public class InvalidEmailTest extends BaseTest {

    @Test
    public void verifyInvalidEmailTest() {
        LoginPage login = new LoginPage(DriverManager.getDriver());

        login.login("invalid@example.com", "passvalid");

        Assert.assertTrue(login.errorDisplayed(),
                "Error message was NOT displayed for invalid email.");
    }
}
