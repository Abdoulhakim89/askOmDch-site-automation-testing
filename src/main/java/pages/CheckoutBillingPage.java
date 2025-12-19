package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutBillingPage {
    private WebDriver driver;
    private By firstNameField = By.id("billing_first_name");
    private By lastNameField = By.id("billing_last_name");
    private By countryField = By.id("select2-billing_country-container");
    private By countrySearchField = By.cssSelector(".select2-search__field");
    private By streetField = By.id("billing_address_1");
    private By townField = By.id("billing_city");
    private By stateField = By.id("billing_state");
    private By postcodeField = By.id("billing_postcode");
    private By emailField = By.id("billing_email");
    private By placeOrderButton = By.id("place_order");
    private By successfulCheckout = By.xpath("//p[contains(@class,'woocommerce-notice--success')]");




    public CheckoutBillingPage(WebDriver driver){
        this.driver = driver;
    }
    public void fillForm(
            String firstName,
            String lastName,
            String country,
            String street,
            String town,
            String state,
            String postcode,
            String email
            ){

        getElement(firstNameField).sendKeys(firstName);
        getElement(lastNameField).sendKeys(lastName);
        getElement(countryField).click();
        getElement(countrySearchField).sendKeys(country);
        getElement(countrySearchField).sendKeys(Keys.ENTER);
        getElement(streetField).sendKeys(street);
        getElement(townField).sendKeys(town);
        getElement(stateField).sendKeys(state);
        getElement(postcodeField).sendKeys(postcode);
        getElement(emailField).sendKeys(email);

    }
    public WebElement getElement(By locator){
        return driver.findElement(locator);
    }
    public void clickPlaceOrderButton() throws InterruptedException{
        Thread.sleep(2000);
        driver.findElement(placeOrderButton).click();
    }
    public String orderPlacedMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(successfulCheckout));
        return driver.findElement(successfulCheckout).getText();
    }


}
