package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import page.LoginPage;

public class LoginTest extends BaseClass {

    @Test(priority = 1)
    public void validLogin() {
    	
    	System.out.println("Executing Login Test through Poll SCM");
    	
    	System.out.println("Testing Jenkins Pipeline Integration");

        LoginPage login = new LoginPage(driver);

        login.login("tomsmith", "SuperSecretPassword!");

        Assert.assertTrue(
            login.getMessage().contains("You logged into a secure area!")
        );
    }

    @Test(priority = 2)
    public void invalidUsername() {

        LoginPage login = new LoginPage(driver);

        login.login("invaliduser", "SuperSecretPassword!");

        Assert.assertTrue(
            login.getMessage().contains("Your username is invalid!")
        );
    }

    @Test(priority = 3)
    public void invalidPassword() {

        LoginPage login = new LoginPage(driver);

        login.login("tomsmith", "wrongpassword");

        Assert.assertTrue(
            login.getMessage().contains("Your password is invalid!")
        );
    }

    @Test(priority = 4)
    public void emptyCredentials() {

        LoginPage login = new LoginPage(driver);

        login.login("", "");

        Assert.assertTrue(
            login.getMessage().contains("Your username is invalid!")
        );
    }

    @Test(priority = 5)
    public void verifyLogout() {

        LoginPage login = new LoginPage(driver);

        login.login("tomsmith", "SuperSecretPassword!");

        login.logout();

        Assert.assertTrue(
            login.getMessage().contains("You logged out of the secure area!")
        );
    }
}
