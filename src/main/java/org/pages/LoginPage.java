package org.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;


public class LoginPage
{
    WebDriver driver;
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
    }

    public void openSauceDemo()
    {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }

    public void enterUsername(String username)
    {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password)
    {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton()
    {
        driver.findElement(loginButton).click();
    }

    public void login(String username, String password)
    {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public String getNextPageUrl()
    {

        return driver.getCurrentUrl();
    }
}
