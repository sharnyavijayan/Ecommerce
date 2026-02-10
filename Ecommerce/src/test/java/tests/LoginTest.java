package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import dataProvider.LoginDataProvider;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
   //Valid user & password
    @Test(dataProvider = "loginData", dataProviderClass = LoginDataProvider.class)
    public void verifyLoginWithValidCredentials(String email, String password) {
    	test.info("Entering valid credentials");
    	
        LoginPage login = new LoginPage(driver, wait);
        login.openLoginPopup();
        login.login(email, password);
        Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials");   
        
        test.pass("User logged in successfully");
        
    }
    
    //Invalid  password
    @Test 
    public void verifyLoginWithIncorrectPassword() {
    	test.info("Invalid password");
        LoginPage login = new LoginPage(driver, wait);
        login.openLoginPopup();
        login.login("sharnya", "wrongpass");

        Assert.assertEquals( login.getAlertMessage(),"Wrong password.");
        test.pass("User couldnt login as password is wrong");
    }
    
    //Empty fields
    @Test
    public void verifyLoginWithEmptyFields() {
    	test.info("Empty field entry");
        LoginPage login = new LoginPage(driver, wait);
        login.openLoginPopup();
        login.login("", "");

        Assert.assertEquals(login.getAlertMessage(), "Please fill out Username and Password." ); 
        test.pass("User couldnt login because of empty field");
    }
    
    //Invalid email format
    @Test
    public void verifyLoginWithInvalidEmailFormat() {
    	test.info("Invalid email format");
        LoginPage login = new LoginPage(driver, wait);
        login.openLoginPopup();
        login.login("sharnya@gmail.com", "password123");

        Assert.assertTrue(
                login.getAlertMessage().contains("User does not exist"), "Invalid email format not handled properly" );
        test.pass("User login with text not as text.com format");
    }
    
    // Password mask field check
    @Test
    public void verifyPasswordFieldIsMasked() {
    	test.info("Password mask");
        LoginPage login = new LoginPage(driver, wait);
        login.openLoginPopup();

        Assert.assertEquals(
                login.getPasswordFieldType(),"password", "Password field is not masked" );
        test.pass("Password field is not masked");
    }
}