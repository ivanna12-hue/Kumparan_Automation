package test;

import core.BaseTest;
import core.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.LoginPage;

public class EmptyInputTest extends BaseTest {

    @Test
    public void verifyLoginWithEmptyEmailAndPassword() {
        LoginPage login = new LoginPage(DriverManager.getDriver());

        login.login("", "");

        Assert.assertTrue(login.errorDisplayed(),
                "Error message was NOT displayed for empty fields.");
    }
}
