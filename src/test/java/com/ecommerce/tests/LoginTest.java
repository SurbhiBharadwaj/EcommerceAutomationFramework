
//tells what steps to do
//controls the flow
//LoginTest controls the flow, LoginPage does the work, BaseTest handles browser.
package com.ecommerce.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.LoginPage;


//BaseTest opens browser FIRST (runs before method from base test)
@Listeners(com.ecommerce.utils.TestListener.class)

public class LoginTest extends BaseTest {

	    @Test
	    public void validLoginTest() {

	        LoginPage loginPageobj = new LoginPage(driver);
	        
	    	//Create LoginPage object
	    	//to use LoginPage methods.
	        //driver here = browser opened in BaseTest,runs
			//   public LoginPage(WebDriver driver) {
			//     this.driver = driver;
			//    }	        
			//NOW LoginPage has browser access.
				        
	        
	        loginPageobj.clickLoginLink();
	        loginPageobj.enterEmail("testuser@gmail.com");
	        loginPageobj.enterPassword("Password@123");
	        loginPageobj.clickLoginButton();
	        
	        //without assertion-it is not a test it is just automation, testNG assumes the test passed, if code runs without any error or exception 
	        // ASSERTION-- with assertion we validate if the result is right or wrong
	        
	        Assert.assertTrue(loginPageobj.isLogoutDisplayed(),
	                "Login failed: Logout link is not visible");


	    }

	}

