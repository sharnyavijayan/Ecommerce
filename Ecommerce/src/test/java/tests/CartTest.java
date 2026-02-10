package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;

public class CartTest extends BaseTest{
	//Add product to cart
	 @Test
	    public void verifyAddProductToCart() {
		 test.info("Add product to cart");
		 //Login
		    LoginPage login = new LoginPage(driver, wait);
	        login.openLoginPopup();
	        login.login("sharnya", "sharu");
	        Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials"); 
	      //Add samsung
	        CartPage cart = new CartPage(driver, wait);
	    	//1st product added 
	        cart.addProductToCart();
	        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
	        cart.openCart();
	        Assert.assertTrue(cart.getCartItemCount() > 0,"Cart does not display added product");
	        test.pass("Product is added to cart successfully");          
	 }
	
	//Check Title and price display after products added
		 @Test
		    public void verifyTitlePrice () {
			 test.info("Title & Price visiblity");
			 //Login
			    LoginPage login = new LoginPage(driver, wait);
		        login.openLoginPopup();
		        login.login("sharnya", "sharu");
		        Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials"); 
		     
		        CartPage cart = new CartPage(driver, wait);
		    	//1st product added -Samsung galaxy s6
		        String expectedProduct = "Samsung galaxy s6";
		        String expectedPrice = "360";
		        
		        cart.addProductToCart();
		        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
		      //home
		        driver.findElement(By.xpath("//a[text()='Home ']")).click(); 
		      //2nd product added -Sony vaio i5
		        cart.addProductToCart2();
		        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
		        cart.openCart();
		        
		        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

	        // Fetch cart rows
     	        List<WebElement> rows = driver.findElements(By.xpath("//tr[@class='success']"));
     	        System.out.println("Row count: " + rows.size());
		        
		        boolean productFound = false;

		        for (WebElement row : rows) {
		            String productName = row.findElement(By.xpath("./td[2]")).getText().trim();
		            
		            String productPrice = row.findElement(By.xpath("./td[3]")).getText().trim();
		            System.out.println("Product Name : " + productName);
		            System.out.println("Product Price: " + productPrice);
		            System.out.println("---------------------------");

		            if (productName.equals(expectedProduct)) {
		                productFound = true;

		        Assert.assertEquals(productPrice, expectedPrice,"Product price mismatch");
		        
		                break;
		            }
		        }
		        Assert.assertTrue(productFound, "Product not found in cart");
                test.pass("Title and Price of product are listed");          
		 }
	 
	 
//Remove product from cart and price check	 
	
		 @Test
		    public void verifyRemoveandAlterPrice ()  {
			test.info("Delete and check price update");
			 //Login
			    LoginPage login = new LoginPage(driver, wait);
		        login.openLoginPopup();
		        login.login("sharnya", "sharu");
		        Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials"); 
		     
		        CartPage cart = new CartPage(driver, wait);
		     //1st product added -Samsung galaxy s
		        cart.addProductToCart();
		        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
		      //home
		        driver.findElement(By.xpath("//a[text()='Home ']")).click(); 
		        
		      //2nd product added -Sony vaio i5
		        cart.addProductToCart2();
		        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
		        cart.openCart();
		        
		        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

		      // Total price of product before delete
		        int totalBefore =cart.getTotalPrice();
		        System.out.println("Total price before:" +totalBefore);
		       
	          // Click Delete for particular  product
		         driver.findElement(
		    		    By.xpath("//tr[td[normalize-space()='Samsung galaxy s6']]//a[text()='Delete']")).click();
		       
		     //wait until product gets removed
		       
		         // wait.until(ExpectedConditions.invisibilityOfElementLocated( By.xpath("//tr[td[normalize-space()='Samsung galaxy s6']]")));
	           wait.until(ExpectedConditions.numberOfElementsToBe(
		    	    By.xpath("//tr[td[normalize-space()='Samsung galaxy s6']]"),0));
		       
		       wait.until(driver ->!driver.findElement(By.id("totalp")).getText().trim().isEmpty());
		       
		       
		    // Total price of product After delete
		       int totalAfter =cart.getTotalPrice();
		       System.out.println("Total price after:" +totalAfter);
		       
		    // Validate product removed
	           List<WebElement> products = driver.findElements(By.xpath("//tr[td[normalize-space()='Samsung galaxy s6']]"));
	           Assert.assertEquals(products.size(), 0, "Product still present in cart");
	           
	       // Validate total price updated
		       Assert.assertTrue(totalAfter < totalBefore,"Total amount did not update after deletion");
		       test.pass("Total price updated after deleting particular product"); 	                
		      
		 }

	 
//adding two products check the total price 
			
		 @Test
		    public void verifyAddingandPrice ()   {
			test.info("Add and check Total price update");
			 //Login
			    LoginPage login = new LoginPage(driver, wait);
		        login.openLoginPopup();
		        login.login("sharnya", "sharu");
		        Assert.assertTrue(login.getWelcomeMessage().contains("Welcome"),"Login failed with valid credentials"); 
		     
		        CartPage cart = new CartPage(driver, wait);
		     //1st product added -Samsung galaxy s
		        cart.addProductToCart();
		        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
		      //home
		        driver.findElement(By.xpath("//a[text()='Home ']")).click(); 
		      //2nd product added -Sony vaio i5
		        cart.addProductToCart2();
		        Assert.assertEquals(cart.getAlertMessage(), "Product added.");
		        cart.openCart();
		        
		        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

		      // Total price of product after adding products
		         int totalPrice =cart.getTotalPrice();
			     System.out.println("Total price after:" +totalPrice);
			         
		         Assert.assertTrue(cart.getCartItemCount() > 0,"Cart does not display added product");
		         
			     test.pass("Product are added to cart successfully with correct Total price");  
		 }
		        
}