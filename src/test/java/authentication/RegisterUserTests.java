package authentication;

import base.BaseTests;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

//Password1 user1.name@gmail.com
public class RegisterUserTests extends BaseTests {
    @Test
    public void registerValidUser(){
        var account = home.accountPageLink();
        String username = "john_doe";
        String email = "john.doe@gmail.com";
        String password = "Password@Doe";
        account.fillRegisterForm_click(username,email,password);
        assertEquals(account.successfulAuthentication(),"Hello "+username+" (not "+username+"? Log out)", "User isn't successfully registered");

    }

    @Test
    public void registerEmptyUsernameUser(){
        var account = home.accountPageLink();
        String username = "";
        String email = "jane.johns@gmail.com";
        String password = "Password@jane";
        account.fillRegisterForm_click(username,email,password);
        assertEquals(account.failedAuthentication(), "Error: Please enter a valid account username.","Authentication error: Registering invalid user");
    }
}
