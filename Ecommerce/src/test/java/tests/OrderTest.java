package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;


import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;
import pages.OrderPage;

public class OrderTest extends BaseTest {

    // 1.Order placed with details
    @Test(priority = 1)
    public void verifyPlaceOrderWithValidDetails() {
    	test.info("Placing order");
    //Login
	    LoginPage login = new LoginPage(driver, wait);
        login.openLoginPopup();
        login.login("sharnya", "sharu");
        Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials"); 
     
        CartPage cart = new CartPage(driver, wait);  
     //Added a product
        cart.addProductToCart();
        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
        cart.openCart();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
        
    	OrderPage order = new OrderPage(driver, wait);
    	
        order.clickPlaceOrder();
        order.fillOrderDetails(
                "Sharnya",
                "India",
                "Chennai",
                "134589",
                "12",
                "2025"
        );

        order.clickPurchase();

        Assert.assertTrue(order.isConfirmationPopupDisplayed(),"Order confirmation popup not displayed");
        String details = order.getConfirmationDetails();
        System.out.println(details);
        Assert.assertTrue(details.contains("Id"),"Order ID not shown");
        Assert.assertTrue(details.contains("Amount"),"Order amount not shown");  
        test.pass("Order is placed with confirmation message");  
    }

    // 2.Order placed without details
    @Test(priority = 2)
    public void verifyPlaceOrderWithEmptyForm() {
    	test.info("Placing order with empty fields");
    //Login
	    LoginPage login = new LoginPage(driver, wait);
        login.openLoginPopup();
        login.login("sharnya", "sharu");
        Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials"); 
     
        CartPage cart = new CartPage(driver, wait);  
     //Added a product
        cart.addProductToCart();
        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
        cart.openCart();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
        
    	OrderPage order = new OrderPage(driver, wait);
    	
        order.clickPlaceOrder();
        wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//button[text()='Purchase']")));
        
        order.clickPurchase();

        Assert.assertEquals( order.getAlertMessage(),"Please fill out Name and Creditcard.");
        
        test.pass("Order couldnt be placed because of empty fields"); 
    }
    	
        

    // 3 Cart added and checked purchase confirmed with valid details
    @Test(priority = 3)
    public void verifyOrderConfirmationPopupDetails() {
    	test.info("Confirmation details");
        //Login
    	    LoginPage login = new LoginPage(driver, wait);
            login.openLoginPopup();
            login.login("sharnya", "sharu");
            Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials"); 
         
            CartPage cart = new CartPage(driver, wait);  
         //Added a product
            cart.addProductToCart();
            Assert.assertEquals(cart.getAlertMessage(), "Product added.");
            cart.openCart();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
            
        	OrderPage order = new OrderPage(driver, wait);
        	
            order.clickPlaceOrder();
            order.fillOrderDetails(
                    "Sharnya",
                    "India",
                    "Chennai",
                    "134589",
                    "12",
                    "2025"
            );

            order.clickPurchase();

            Assert.assertTrue(order.isConfirmationPopupDisplayed(),"Order confirmation popup not displayed");
            String title = order.getConfirmationTitle();
            String details = order.getConfirmationDetails();
            System.out.println(title);
            System.out.println(details);
            Assert.assertTrue(title.contains("Thank you"),  "Confirmation title incorrect");
            Assert.assertTrue(details.contains("Id"),"Order ID not shown");
            Assert.assertTrue(details.contains("Amount"),"Order amount not shown");  
            test.pass("Order done with Thank you message");  
       
    }
}

    


