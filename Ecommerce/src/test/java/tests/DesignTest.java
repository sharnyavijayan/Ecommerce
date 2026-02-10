package tests;

import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;


//Horizontal scrolling check
public class DesignTest extends BaseTest {
	@Test
    public void responsiveDesign() throws InterruptedException {
		
		   test.info("Scrolling check");
	        // Simulate mobile screen size
	        driver.manage().window().setSize(new Dimension(375, 667));
            //wait
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        wait.until(webDriver ->
	                ((JavascriptExecutor) webDriver)
	                        .executeScript("return document.readyState")
	                        .equals("complete"));


	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        long viewportWidth = (long) js.executeScript("return window.innerWidth;");
	        long pageWidth = (long) js.executeScript("return document.body.scrollWidth;");

	        System.out.println("Viewport Width: " + viewportWidth);
	        System.out.println("Page Width: " + pageWidth);

	        Assert.assertTrue(pageWidth <= viewportWidth,"Horizontal scrolling detected on mobile view");
	        test.pass("Vertical scrolling shown");  
	}
}
