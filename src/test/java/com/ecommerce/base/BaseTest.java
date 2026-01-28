//Test starts
//2️⃣ BaseTest opens browser
//3️⃣ LoginTest gets browser
//4️⃣ LoginTest gives browser to LoginPage
//5️⃣ LoginPage uses browser to act on elements
//6️⃣ Test finishes
//7️⃣ BaseTest closes browser
//opens & closes browser
package com.ecommerce.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	protected WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	@AfterMethod
	public void tearDown() {
	    driver.quit();
	}
	
    //added for listeners
    public WebDriver getDriver() {
        return driver;
    }
	
}
