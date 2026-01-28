//knows where login elements are
package com.ecommerce.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By loginLink = By.linkText("Log in");
    By emailField = By.id("Email");
    By passwordField = By.id("Password");
    By loginButton = By.cssSelector("input[value='Log in']");
    By logoutLink = By.linkText("Log out"); 


    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
    
    
//    Use findElement() when you EXPECT element to be present (in our case exception)
    
//   findElement() throws NoSuchElementException when element is not found,
//    so for validations we use findElements() to safely return a boolean. 
    
//    public boolean isLogoutDisplayed() {
//        return driver.findElement(logoutLink).isDisplayed();
//    }

    
    
    
//Use findElements() when you want true/false
//    Returns a List of elements
//
//    If element NOT found → returns empty list   
//    .size() > 0 means:
//
//    	size() == 0 → Logout NOT present → return false
//
//    	size() > 0 → Logout present → return true
    
    
    public boolean isLogoutDisplayed() {
        return driver.findElements(By.linkText("Log out")).size() > 0;
    }
    
    
    
}
