
package com.homework.tests;

import com.homework.base.BaseTest;
import com.homework.pages.HomePage;
import com.homework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    
    private LoginPage loginPage;
    
    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
    }
    
    @Test(priority = 1, description = "Verify login page elements are displayed")
    public void testLoginPageElementsDisplayed() {
        log.info("Testing login page elements visibility");
        
        Assert.assertTrue(
            loginPage.isUsernameFieldDisplayed(),
            "Username field should be displayed"
        );
        Assert.assertTrue(
            loginPage.isPasswordFieldDisplayed(),
            "Password field should be displayed"
        );
        Assert.assertTrue(
            loginPage.isLoginButtonEnabled(),
            "Login button should be enabled"
        );
    }
    
    @Test(priority = 2, description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        log.info("Testing successful login");
        
        // Get credentials from config or use test data
        String username = config.getProperty("validUsername", "testuser");
        String password = config.getProperty("validPassword", "Test@123");
        
        HomePage homePage = loginPage.performLogin(username, password);
        
        Assert.assertTrue(
            homePage.isWelcomeMessageDisplayed(),
            "Welcome message should be displayed after successful login"
        );
        Assert.assertTrue(
            homePage.isUserLoggedIn(),
            "User should be logged in"
        );
        
        log.info("Login successful!");
    }
    
    @Test(priority = 3, description = "Verify login fails with invalid credentials", 
          dataProvider = "invalidCredentials")
    public void testLoginWithInvalidCredentials(String username, String password) {
        log.info("Testing login with invalid credentials: " + username);
        
        loginPage.enterUsername(username)
                 .enterPassword(password)
                 .clickLoginButton();
        
        Assert.assertTrue(
            loginPage.isErrorMessageDisplayed(),
            "Error message should be displayed for invalid credentials"
        );
        
        String errorMsg = loginPage.getErrorMessage();
        Assert.assertFalse(
            errorMsg.isEmpty(),
            "Error message should not be empty"
        );
        
        log.info("Error message displayed: " + errorMsg);
    }
    
    @Test(priority = 4, description = "Verify login with empty username")
    public void testLoginWithEmptyUsername() {
        log.info("Testing login with empty username");
        
        loginPage.enterUsername("")
                 .enterPassword("Test@123")
                 .clickLoginButton();
        
        Assert.assertTrue(
            loginPage.isErrorMessageDisplayed(),
            "Error message should be displayed for empty username"
        );
    }
    
    @Test(priority = 5, description = "Verify login with empty password")
    public void testLoginWithEmptyPassword() {
        log.info("Testing login with empty password");
        
        loginPage.enterUsername("testuser")
                 .enterPassword("")
                 .clickLoginButton();
        
        Assert.assertTrue(
            loginPage.isErrorMessageDisplayed(),
            "Error message should be displayed for empty password"
        );
    }
    
    @DataProvider(name = "invalidCredentials")
    public Object[][] getInvalidCredentials() {
        return new Object[][] {
            {"invaliduser", "invalidpass"},
            {"user@test.com", "wrongpass"},
            {"testuser", "wrong123"},
        };
    }
}
