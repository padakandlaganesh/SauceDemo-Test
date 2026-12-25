package org.tests;

import org.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest
{
    LoginPage loginPage;

    @BeforeClass
    public void instantiateLoginPage()
    {
        loginPage = new LoginPage(DriverManager.driver);
    }

    @Test(priority = 1)
    public void openWebsite()
    {
        loginPage.openSauceDemo();
    }

    @Test(priority = 2)
    public void loginToSite()
    {
        loginPage.login("standard_user","secret_sauce");
    }

    @Test(priority = 3)
    public void checkLogin()
    {
        String url = loginPage.getNextPageUrl();
        Assert.assertTrue(url.contains("inventory"));
    }
}