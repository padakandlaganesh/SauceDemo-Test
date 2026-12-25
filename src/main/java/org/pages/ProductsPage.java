package org.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage
{
    WebDriver driver;

    private By bag = By.xpath("//*[@id='item_4_img_link']");

    public ProductsPage(WebDriver driver)
    {
        this.driver = driver;
    }

    public void clickOnbag()
    {
        driver.findElement(bag).click();
    }
}
