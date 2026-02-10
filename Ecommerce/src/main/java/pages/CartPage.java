package pages;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {


	    WebDriver driver;
	    WebDriverWait wait;

	    // Locators
	    By productLink = By.linkText("Samsung galaxy s6");
	    By productLink2 = By.linkText("Sony vaio i5");
	    By addToCartBtn = By.linkText("Add to cart");
	    By cartLink = By.id("cartur");
	    By cartRows = By.xpath("//tr[@class='success']");
	    By deleteBtn = By.linkText("Delete");
	    By totalPrice = By.id("totalp");

	    public CartPage(WebDriver driver, WebDriverWait wait) {
	        this.driver = driver;
	        this.wait = wait;
	    }

	   
	    public void addProductToCart() {
	        wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
	        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
	    }
	    
	    public void addProductToCart2() {
	        wait.until(ExpectedConditions.elementToBeClickable(productLink2)).click();
	        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
	    }
	    

	    
	    public String getAlertMessage() {
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String msg = alert.getText();
	        alert.accept();
	        return msg;
	    }

	    
	    public void openCart() {
	        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(cartRows));
	    }

	   
	    public int getCartItemCount() {
	        List<WebElement> items = driver.findElements(cartRows);
	        return items.size();
	    }

	 
	    public int getTotalPrice() {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(totalPrice));
	        return Integer.parseInt(driver.findElement(totalPrice).getText());
	    }
	}

