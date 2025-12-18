package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Storage;

import java.security.cert.CertStoreParameters;

public class Homepage {
    private WebDriver driver;

    public Homepage(WebDriver driver){
        this.driver = driver;
    }
    public void linkClicker(String id){
        driver.findElement(By.cssSelector(id)).click();
    }


    public StorePage storePageLink(){
        linkClicker("#menu-item-1227 a");
        return new StorePage(driver);
    }
    public MenPage menPageLink(){
        linkClicker("#menu-item-1228 a");
        return new MenPage(driver);
    }
    public WomenPage womenPageLink(){
        linkClicker("#menu-item-1229 a");
        return new WomenPage(driver);
    }
    public AccessoriesPage accessoriesPageLink(){
        linkClicker("#menu-item-1230 a");
        return new AccessoriesPage(driver);
    }
    public AccountPage accountPageLink(){
        linkClicker("#menu-item-1237 a");
        return new AccountPage(driver);
    }
    public AboutPage aboutPageLink(){
        linkClicker("#menu-item-1232 a");
        return new AboutPage(driver);
    }
    public ContactPage contactPageLink(){
        linkClicker("#menu-item-1233 a");
        return new ContactPage(driver);
    }
    public CartPage cartPageLink(){
        driver.findElement(By.cssSelector(".ast-site-header-cart-li> .cart-container")).click();
        return new CartPage(driver);
    }


}
