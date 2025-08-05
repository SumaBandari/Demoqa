package com.demoqa.tests.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;

    private By usernameField = By.id("userName");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login");
    By logoutBtn = By.id("submit");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String uname, String pwd) {
        driver.findElement(usernameField).sendKeys(uname);
        driver.findElement(passwordField).sendKeys(pwd);

        WebElement loginBtn = driver.findElement(loginButton);

        // Scroll to login button
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", loginBtn);

        // Wait for it to be clickable
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(loginBtn));

        // Use JS to click to bypass iframe obstruction
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn);
    }

    public boolean isLogoutVisible() {
        // Wait until the logout button is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement logoutElement = wait.until(ExpectedConditions.visibilityOfElementLocated(logoutBtn));
        return logoutElement.isDisplayed();
    }
    
    public boolean Logout() {
    	
    }
}
