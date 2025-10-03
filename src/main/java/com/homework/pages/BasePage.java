package com.homework.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
    protected AndroidDriver driver;
    protected WebDriverWait wait;
    protected Logger log = LogManager.getLogger(this.getClass());
    
    public BasePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    
    protected void click(WebElement element, String elementName) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            log.info("Clicked on: " + elementName);
        } catch (Exception e) {
            log.error("Failed to click on: " + elementName, e);
            throw e;
        }
    }
    
    protected void sendKeys(WebElement element, String text, String elementName) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            element.clear();
            element.sendKeys(text);
            log.info("Entered '" + text + "' in: " + elementName);
        } catch (Exception e) {
            log.error("Failed to enter text in: " + elementName, e);
            throw e;
        }
    }
    
    protected String getText(WebElement element, String elementName) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            String text = element.getText();
            log.info("Got text from " + elementName + ": " + text);
            return text;
        } catch (Exception e) {
            log.error("Failed to get text from: " + elementName, e);
            throw e;
        }
    }
    
    protected boolean isDisplayed(WebElement element, String elementName) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            boolean displayed = element.isDisplayed();
            log.info(elementName + " is displayed: " + displayed);
            return displayed;
        } catch (Exception e) {
            log.error(elementName + " is not displayed", e);
            return false;
        }
    }
    
    protected void waitForElement(By locator, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(
            driver, 
            Duration.ofSeconds(timeoutSeconds)
        );
        customWait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    protected void hideKeyboard() {
        try {
            driver.hideKeyboard();
            log.info("Keyboard hidden");
        } catch (Exception e) {
            log.warn("Keyboard was not present or already hidden");
        }
    }
}