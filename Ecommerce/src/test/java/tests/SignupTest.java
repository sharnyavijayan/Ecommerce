package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SignupPage;

public class SignupTest extends BaseTest {

    //Unique userId and password
    @Test
    public void verifySignUpWithUniqueCredentials() {
    	test.info("Sign up process");
    	SignupPage signUp = new SignupPage(driver, wait);
        signUp.openSignUpPopup();
        signUp.signUp("aswin" + System.currentTimeMillis(), "achu");

        String alertMsg = signUp.getAlertMessage();
        Assert.assertEquals(alertMsg, "Sign up successful.");
        test.pass("Sign in successfully");
    }

    //Existing userId and password
    @Test  
    public void verifySignUpWithExistingUsername() {
    	test.info("Existing userId and password");
    	SignupPage signUp = new SignupPage(driver, wait);
        signUp.openSignUpPopup();
        signUp.signUp("sharnya", "sharu");

        String alertMsg = signUp.getAlertMessage();
        Assert.assertEquals(alertMsg, "This user already exist.");
        test.pass("User already exist");
    }

    //Empty entry
    @Test
    public void verifySignUpWithEmptyFields(){
    	test.info("Empty fields");
    	SignupPage signUp = new SignupPage(driver, wait);
        signUp.openSignUpPopup();
        signUp.signUp("", "");
      

        String alertMsg = signUp.getAlertMessage();
        Assert.assertEquals(alertMsg, "Please fill out Username and Password.");
        test.pass("Couldnt Signup because of Empty fields");
    }
}

