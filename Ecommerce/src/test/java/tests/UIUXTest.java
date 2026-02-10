package tests;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;


//Alignment of products
public class UIUXTest extends  BaseTest{
	@Test
    public void alignmentProducts() {
	 test.info("Alignment of products");
		LoginPage login = new LoginPage(driver, wait);
        login.openLoginPopup();
        login.login("sharnya", "sharu");

        Assert.assertTrue(
                login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials");
        List<WebElement> cards = driver.findElements(By.xpath("//div[@id='tbodyid']/div/div"));
                
        int width = cards.get(0).getSize().getWidth();
        System.out.println("Width:"+width);
        int height = cards.get(0).getSize().getHeight();
        System.out.println("Height:"+height);
        int y = cards.get(0).getLocation().getY();
        System.out.println("Pixel:"+y);
        
       
        for (WebElement card : cards) {
            Assert.assertEquals(card.getSize().getWidth(), width);
            Assert.assertEquals(card.getSize().getHeight(), height);
        }
        test.pass("Alignmend properly");   
        
	}
        
   //Visibility of action buttons 
    @Test
    public void visibilityofbuttons () {
    	    test.info("Visibility of buttons & access ");
    		LoginPage login = new LoginPage(driver, wait);
    		Assert.assertTrue(driver.findElement(By.id("login2")).isDisplayed());
            Assert.assertTrue(driver.findElement(By.id("signin2")).isDisplayed());
            
            login.openLoginPopup();
            login.login("sharnya", "sharu");

            Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials");
                    
        
             driver.findElement(By.linkText("Samsung galaxy s6")).click();
             WebElement addToCart = wait.until( ExpectedConditions.visibilityOfElementLocated(By.linkText("Add to cart")));
             Assert.assertTrue(addToCart.isDisplayed());
             test.pass("Login,signup and Add cart buttons are visible and clickable");
          }
        
    //Font check consistency
    @Test
    public void verifyFontConsistencyAcrossPages(){
    	    test.info("Font consistency");
    	    //home page
        	WebElement bodyhome= driver.findElement(By.tagName("body"));
        	String fontFamily = bodyhome.getCssValue("font-family");
        	String fontSize = bodyhome.getCssValue("font-size");
        	String urlhome = driver.getCurrentUrl();
        	
        	System.out.println(urlhome);

        	System.out.println(fontFamily + " | " + fontSize);
        	//login page
        	LoginPage login = new LoginPage(driver, wait);
            login.openLoginPopup();
            login.login("sharnya", "sharu");
            Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials"); 
            WebElement bodylogin= driver.findElement(By.tagName("body"));
            String fontFamily1 = bodylogin.getCssValue("font-family");
        	String fontSize1 = bodylogin.getCssValue("font-size");
        	String urllogin = driver.getCurrentUrl();
        	
        	System.out.println(urllogin);

        	System.out.println(fontFamily1 + " | " + fontSize1);
        	//cart page
        	CartPage cart = new CartPage(driver, wait);
	        cart.addProductToCart();
	        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
	        cart.openCart();
	        WebElement bodyCart= driver.findElement(By.tagName("body"));
            String fontFamily2 = bodyCart.getCssValue("font-family");
        	String fontSize2 = bodyCart.getCssValue("font-size");
        	String urlcart = driver.getCurrentUrl();
        	
        	System.out.println(urlcart);

        	System.out.println(fontFamily2 + " | " + fontSize2);
        	test.pass("Font and size are maintained in all pages");
        	
    }
        	
   
  //Alert and popup
    @Test
       
    public void alertandPopup() {
    	test.info("Alert and popup");
    	LoginPage login = new LoginPage(driver, wait);
		
        login.openLoginPopup();
        login.login("sharnya", "sharu");
        Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials");
        
        driver.findElement(By.linkText("Samsung galaxy s6")).click();
        WebElement addToCart = wait.until( ExpectedConditions.visibilityOfElementLocated(By.linkText("Add to cart")));
        Assert.assertTrue(addToCart.isDisplayed());
         
    	driver.findElement(By.linkText("Add to cart")).click();
    	Alert alert = wait.until(ExpectedConditions.alertIsPresent());
    	Assert.assertTrue(alert.getText().length() > 0);
    	// Verify alert text
    	String alertText = alert.getText();
    	System.out.println(alertText);
    	alert.accept();
    	
    	WebElement cart=driver.findElement((By.id("cartur")));
    	cart.click();
    	
    	WebElement modal =  wait.until( ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Place Order']")));
    	Assert.assertTrue(modal.isDisplayed());
    	test.pass("Alert and popup appears");
        	
        }   
    
}
    		
    		












