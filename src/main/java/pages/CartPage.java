package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private By quantity = By.cssSelector("input[type='number']");
    private By updateButton = By.cssSelector("button[name='update_cart']");
    private By updatedCartMessage = By.cssSelector("div[role='alert']");
    private By proceedToCheckout = By.xpath("//a[contains(@class,'checkout-button')]");

    public CartPage(WebDriver driver){
        this.driver = driver;
    }

    public void incrementQuantity(String productToIncrement,int quantityToAdd){
        var product = driver.findElement(By.xpath("//tr[td[a[contains(text(),'"+productToIncrement+"')]]]"
        ));
        var quantityInput = product.findElement(quantity);
        quantityInput.sendKeys(Keys.CONTROL + "A");
        quantityInput.sendKeys(String.valueOf(quantityToAdd));
    }

    public void clickUpdateButton(){
        driver.findElement(updateButton).click();
    }
    public String updatedMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(updatedCartMessage));
        return driver.findElement(updatedCartMessage).getText();
    }

    //click checkout
    public CheckoutBillingPage clickProceed(){
        driver.findElement(proceedToCheckout).click();
        return new CheckoutBillingPage(driver);
    }


}
