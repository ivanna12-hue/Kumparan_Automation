package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "loginBtn")
    private WebElement loginButton;

    @FindBy(xpath = "//a[contains(text(),'Forgot Password?')]")
    private WebElement forgotPasswordText;

    @FindBy(xpath = "//*[contains(text(),'Invalid email or password')]")
    private WebElement errorMessage;


    public void enterEmail(String email) {
        waitForVisibility(emailField);
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        waitForVisibility(passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        waitForVisibility(loginButton);
        loginButton.click();
    }

    public void clickForgotPasswordText() {
        waitForVisibility(forgotPasswordText);
        forgotPasswordText.click();
    }

    public boolean errorDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }
}
