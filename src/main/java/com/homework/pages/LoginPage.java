package com.homework.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    
    // Page elements using AndroidFindBy
    @AndroidFindBy(xpath = "//android.widget.EditText[@text='Email']")
    private WebElement usernameField;
    
    @AndroidFindBy(xpath = "//android.widget.EditText[@text='Password']")
    private WebElement passwordField;
    
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Log In']")
    private WebElement loginButton;
    
    @AndroidFindBy(id = "com.example.homework:id/errorTextView")
    private WebElement errorMessage;
    
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\" SignUp\"]")
    private WebElement signUpLink;
    
    @AndroidFindBy(id = "com.example.homework:id/forgotPasswordLink")
    private WebElement forgotPasswordLink;
    
    // Constructor
    public LoginPage(AndroidDriver driver) {
        super(driver);
        log.info("LoginPage initialized");
    }
    
    // Page actions
    public LoginPage enterUsername(String username) {
        sendKeys(usernameField, username, "Username Field");
        return this;
    }
    
    public LoginPage enterPassword(String password) {
        sendKeys(passwordField, password, "Password Field");
        return this;
    }
    
    public void clickLoginButton() {
        click(loginButton, "Login Button");
    }
    
    public HomePage performLogin(String username, String password) {
        log.info("Performing login with username: " + username);
        enterUsername(username);
        enterPassword(password);
        hideKeyboard();
        clickLoginButton();
        return new HomePage(driver);
    }
    
    public String getErrorMessage() {
        return getText(errorMessage, "Error Message");
    }
    
    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage, "Error Message");
    }
    
    public void clickForgotPassword() {
        click(forgotPasswordLink, "Forgot Password Link");
    }
    
    public void clickSignUp() {
        click(signUpLink, "Sign Up Link");
    }
    
    public boolean isLoginButtonEnabled() {
        boolean enabled = loginButton.isEnabled();
        log.info("Login button enabled status: " + enabled);
        return enabled;
    }
    
    // Validation methods
    public boolean isUsernameFieldDisplayed() {
        return isDisplayed(usernameField, "Username Field");
    }
    
    public boolean isPasswordFieldDisplayed() {
        return isDisplayed(passwordField, "Password Field");
    }
}