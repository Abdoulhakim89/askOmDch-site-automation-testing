package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import pages.Homepage;

public class BaseTests {
    private WebDriver driver;
    protected Homepage home;

    @BeforeClass
    public void startUp(){
        driver = new ChromeDriver();
        goHome();

    }
    @BeforeMethod
    public void goHome(){
        driver.get("https://askomdch.com/");
        home = new Homepage(driver);
    }

//    @AfterClass
//    public void quit(){
//        driver.quit();
//    }
}
