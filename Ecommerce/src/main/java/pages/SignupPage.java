package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignupPage {


	    WebDriver driver;
	    WebDriverWait wait;

	    // Locators
	    By signUpLink = By.id("signin2");
	    By usernameField = By.id("sign-username");
	    By passwordField = By.id("sign-password");
	    By signUpButton = By.xpath("//button[text()='Sign up']");

	    public SignupPage(WebDriver driver, WebDriverWait wait) {
	        this.driver = driver;
	        this.wait = wait;
	    }

	    public void openSignUpPopup() {
	        driver.findElement(signUpLink).click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));      
	    }

	    public void signUp(String username, String password) {
	        driver.findElement(usernameField).clear();
	        driver.findElement(usernameField).sendKeys(username);

	        driver.findElement(passwordField).clear();
	        driver.findElement(passwordField).sendKeys(password);

	        driver.findElement(signUpButton).click();
	    }

	    public String getAlertMessage() {
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String msg = alert.getText();
	        alert.accept();
	        return msg;
	    }
	  

	}
