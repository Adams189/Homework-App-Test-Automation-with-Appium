package com.homework.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {
    
    @AndroidFindBy(id = "com.example.homework:id/welcomeTextView")
    private WebElement welcomeMessage;
    
    @AndroidFindBy(id = "com.example.homework:id/profileIcon")
    private WebElement profileIcon;
    
    @AndroidFindBy(id = "com.example.homework:id/logoutButton")
    private WebElement logoutButton;
    
    public HomePage(AndroidDriver driver) {
        super(driver);
        log.info("HomePage initialized");
    }
    
    public boolean isWelcomeMessageDisplayed() {
        return isDisplayed(welcomeMessage, "Welcome Message");
    }
    
    public String getWelcomeMessage() {
        return getText(welcomeMessage, "Welcome Message");
    }
    
    public void clickProfile() {
        click(profileIcon, "Profile Icon");
    }
    
    public LoginPage logout() {
        log.info("Performing logout");
        click(logoutButton, "Logout Button");
        return new LoginPage(driver);
    }
    
    public boolean isUserLoggedIn() {
        return isDisplayed(profileIcon, "Profile Icon");
    }
}
