package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LogoutTest extends BaseTest{
	//Logout
	@Test
    public void verifyLogout() {
		test.info("Logout");
        LoginPage login = new LoginPage(driver, wait);
        //login process
        login.openLoginPopup();
        login.login("sharnya", "sharu");

        Assert.assertTrue(
                login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials");
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout2")));

        // Logout process
        driver.findElement(By.id("logout2")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login2")));
        
        Assert.assertTrue(driver.findElement(By.id("login2")).isDisplayed(), "Login button is not visible after logout");
        test.pass("Login user got logout to home page with login option");        
    }
        
 }
    

