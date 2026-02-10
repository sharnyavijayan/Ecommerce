package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	

	    WebDriver driver;
	    WebDriverWait wait;

	    // Categories
	    By phonesCategory = By.linkText("Phones");
	    By laptopsCategory = By.linkText("Laptops");
	    By monitorsCategory = By.linkText("Monitors");

	    // Navbar
	    By homeLink = By.xpath("//a[text()='Home '] ");
	    By cartLink = By.id("cartur");
	    By contactLink = By.xpath("//a[text()='Contact'] ");

	    // Products
        By productTitles =  By.xpath("//h4[@class='card-title']");
        By productPrice = By.xpath("//h5[contains(text(),'$')]");
        By productDescription = By.id("article");
	    
	    
	  

	    public HomePage(WebDriver driver, WebDriverWait wait) {
	        this.driver = driver;
	        this.wait = wait;
	    }

	    public void clickPhones() {
	        driver.findElement(phonesCategory).click();
	    }

	    public void clickLaptops() {
	        driver.findElement(laptopsCategory).click();
	    }

	    public void clickMonitors() {
	        driver.findElement(monitorsCategory).click();
	    }

	    public List<WebElement> getProducts() {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitles));
	        return driver.findElements(productTitles);
	    }

	    public void clickHome() {
	        driver.findElement(homeLink).click();
	    }

	    public void clickCart() {
	        driver.findElement(cartLink).click();
	    }

	    public void clickContact() {
	        driver.findElement(contactLink).click();
	    }

	    public void openFirstProduct() {
	        wait.until(ExpectedConditions.elementToBeClickable(productTitles)).click();
	    }
	    public boolean isProductTitleDisplayed() {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitles)).isDisplayed();
	    }

	    public boolean isPriceDisplayed() {
	        return driver.findElement(productPrice).isDisplayed();
	    }

	    public boolean isDescriptionDisplayed() {
	        return driver.findElement(productDescription).isDisplayed();
	    }
	}

