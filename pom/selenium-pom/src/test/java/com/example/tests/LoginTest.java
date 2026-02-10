package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.Loginpage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        Loginpage loginPage = new Loginpage(driver);

        loginPage.login("tomsmith", "SuperSecretPassword!");

        String message = loginPage.getSuccessMessage();

        Assert.assertTrue(
                message.contains("You logged into a secure area"),
                "Login was not successful"
        );
    }
}
