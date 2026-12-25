package org.tests;

import org.openqa.selenium.WebDriver;
import org.pages.ProductsPage;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ProductsTest
{
    ProductsPage productsPage;

    @BeforeClass
    public void instantiateProductsPage()
    {
        productsPage = new ProductsPage(DriverManager.driver);
    }

    @Test
    public void clickOnBag()
    {
        productsPage.clickOnbag();
    }
}