package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {
    private WebDriver driver;
    private By loginUsername = By.id("username");
    private By loginPassword = By.id("password");
    private By loginButton = By.cssSelector("button[name='login']");
    private By registerUsername =By.id("reg_username");
    private By registerEmail = By.id("reg_email");
    private By registerPassword = By.id("reg_password");
    private By registerButton = By.cssSelector("button[name='register']");
    private By successMessage = By.xpath(".//p[contains(text(),'Hello')]");
    private By errorMessage = By.cssSelector("ul[role='alert'] li");
    private By rememberme = By.id("rememberme");


    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillRegisterForm_click(String username, String email, String password){
        var usernameField = driver.findElement(registerUsername);
        var emailField = driver.findElement(registerEmail);
        var passwordField = driver.findElement(registerPassword);

        usernameField.sendKeys(username);
        emailField.sendKeys(email);
        passwordField.sendKeys(password);
        driver.findElement(registerButton).click();

    }

    public void fillLoginForm_click(String username, String password){
        var usernameField = driver.findElement(loginUsername);
        var passwordField = driver.findElement(loginPassword);

        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
//        driver.findElement(rememberme).click();
//        driver.findElement(loginButton).click();


    }
    public String successfulAuthentication(){
        System.out.println(driver.findElement(successMessage).getText());
        return driver.findElement(successMessage).getText();
    }
    public String failedAuthentication(){
        System.out.println(driver.findElement(errorMessage).getText());
        return driver.findElement(errorMessage).getText();
    }

}
