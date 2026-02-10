package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage {


    WebDriver driver;
    WebDriverWait wait;

    // Locators
   // By cartLink = By.id("cartur");
    //By productLink = By.linkText("Samsung galaxy s6");
   // By addToCartBtn = By.linkText("Add to cart");
    By placeOrderBtn = By.xpath("//button[text()='Place Order']");
    By nameField = By.id("name");
    By countryField = By.id("country");
    By cityField = By.id("city");
    By cardField = By.id("card");
    By monthField = By.id("month");
    By yearField = By.id("year");
    By purchaseBtn = By.xpath("//button[text()='Purchase']");
    By confirmationPopup = By.className("sweet-alert");
    By confirmationText = By.xpath("//h2[text()='Thank you for your purchase!']");
    By confirmationDetails = By.xpath("//p[@class='lead text-muted ']");

   public OrderPage(WebDriver driver, WebDriverWait wait) {
	   this.driver = driver;
       this.wait = wait;
   }
    
//    public void openCart() {
//        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
//    }
    
//    public void addProductToCart() {
//        wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
//        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
//    }

    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
    }

    public void fillOrderDetails(String name, String country, String city,
                                 String card, String month, String year) {
    	
    	wait.until(ExpectedConditions.visibilityOfElementLocated(placeOrderBtn));

        wait.until(ExpectedConditions.elementToBeClickable(nameField)).sendKeys(name);

        driver.findElement(countryField).sendKeys(country);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(cardField).sendKeys(card);
        driver.findElement(monthField).sendKeys(month);
        driver.findElement(yearField).sendKeys(year);
    }

    public void clickPurchase() {
        driver.findElement(purchaseBtn).click();
    }

    public boolean isConfirmationPopupDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationPopup)).isDisplayed();
    }

    public String getConfirmationTitle() {
        return driver.findElement(confirmationText).getText();
    }

    public String getConfirmationDetails() {
        return driver.findElement(confirmationDetails).getText();
    }
    
    public String getAlertMessage() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String msg = alert.getText();
        alert.accept();
        System.out.println(msg);
        return msg;
    }
}

