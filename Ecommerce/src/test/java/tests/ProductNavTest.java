package tests;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;


public class ProductNavTest extends BaseTest {

   HomePage home;
   
   //Browsing categories
    @Test
    public void verifyBrowseProductCategories() {
    test.info("Browsing categories");	
    home = new HomePage(driver, wait);
    //Phone category	
       home.clickPhones();
       List<WebElement> phoneList= home.getProducts();
       System.out.println("Phones available:");

       for (WebElement phone : phoneList) {
           System.out.println(phone.getText());
             }
       Assert.assertTrue(home.getProducts().size() > 0);
       System.out.println("*************");
     //Laptop category
        home.clickLaptops();
        List<WebElement> laptopList= home.getProducts();
        System.out.println("Laptops available:");

        for (WebElement laptop : laptopList) {
            System.out.println(laptop.getText());
        }
        Assert.assertTrue(home.getProducts().size() > 0);
        System.out.println("*************");
      //Monitor category
        home.clickMonitors();
        List<WebElement> monitorList= home.getProducts();
        System.out.println("Monitors available:");

        for (WebElement monitor :monitorList) {
            System.out.println(monitor.getText());
        }
        Assert.assertTrue(home.getProducts().size() > 0);
        test.pass("All categories are displayed"); 
    }
    
    //Product details displayed
    @Test
    public void verifyProductDetailsPage() {
    	test.info("Product details displayed");	
    	home = new HomePage(driver, wait);
    	
    	home.clickLaptops();
    	wait.until(ExpectedConditions.elementToBeClickable( By.linkText("Sony vaio i5"))).click();
    	
    	By productImage = By.xpath("//div[@class='item active']//img");
	    By productTitle = By.xpath("//h2[@class='name']");
	    By productPrice = By.xpath("//h3[@class='price-container']");
	    By productDescription = By.xpath("//div[@id='more-information']//p");
	    
    	// Wait until product page loads
    	wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
    	
    	WebElement title = driver.findElement(productTitle);
    	Assert.assertTrue(title.isDisplayed(), "Product title is not displayed");
    	System.out.println("Title: " + title.getText());

    	// Verify product image is displayed
    	WebElement image = driver.findElement(productImage);
    	Assert.assertTrue(image.isDisplayed(), "Product image is not displayed");

    	// Verify price is displayed
    	WebElement price = driver.findElement(productPrice);
    	Assert.assertTrue(price.isDisplayed(), "Product price is not displayed");
    	System.out.println("Price: " + price.getText());

    	// Verify description is displayed
    	WebElement description = driver.findElement(productDescription);
    	Assert.assertTrue(description.isDisplayed(), "Product description is not displayed");
    	System.out.println("Product Description: " + description.getText());
    	test.pass("All details of the product are displayed"); 
    }
    
    //Home navigation
    @Test
    public void verifyHomeNavigation() {
    	test.info("Home page navgiation & products details");	
    	home = new HomePage(driver, wait);
    	home.clickHome();
    	List<WebElement> productList= home.getProducts();
        System.out.println("Products available:");

        for (WebElement product : productList) {
            System.out.println(product.getText());
              }
        Assert.assertTrue(home.getProducts().size() > 0,"Home page products not displayed");
        test.pass("home page products are displayed"); 
    }
    
    //Navigation
    @Test
    public void verifyNavbarLinks() {
    	test.info("Navigation links");	
    	home = new HomePage(driver, wait);
        // Home
    	home.clickHome();
        Assert.assertTrue(driver.getCurrentUrl().contains("index"));

        // Cart
        home.clickCart();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"));

        // Contact
        home.clickContact();
        WebElement contactModalTitle = wait.until( ExpectedConditions.visibilityOfElementLocated(By.id("exampleModalLabel")));
        Assert.assertEquals(contactModalTitle.getText(), "New message");
        test.pass("Pages are navigated correctly"); 
        }
}

