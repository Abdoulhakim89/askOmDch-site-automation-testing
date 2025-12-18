package authentication;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class LoginUserTests extends BaseTests {
    @Test
    public void loginValidUser(){
        var account = home.accountPageLink();
        String username = "john_doe";
        String password = "Password@Doe";
        account.fillLoginForm_click(username,password);
        assertEquals(account.successfulAuthentication(),"Hello "+username+" (not "+username+"? Log out)", "User isn't successfully registered");

    }
    @Test
    public void loginNonexistentUser(){
        var account = home.accountPageLink();
        String username = "non-existent-user";
        String password = "Password@non";
        account.fillLoginForm_click(username,password);
        assertEquals(account.failedAuthentication(),"Error: The username "+username+" is not registered on this site. If you are unsure of your username, try your email address instead.","User isn't successfully registered");

    }
    @Test
    public void loginWrongPassword(){
        var account = home.accountPageLink();
        String username = "john_doe";
        String password = "wrong@password";
        account.fillLoginForm_click(username,password);
        assertEquals(account.failedAuthentication(),"Error: The password you entered for the username "+username+" is incorrect. Lost your password?", "User isn't successfully registered");

    }
}
