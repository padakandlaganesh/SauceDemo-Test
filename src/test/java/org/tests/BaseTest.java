package org.tests;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest
{
    @BeforeSuite
    public void setUp()
    {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-notifications");

        options.addArguments("--disable-features=PasswordLeakDetection");

        Map<String, Object> prefs = new HashMap<>();

        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        DriverManager.driver = new ChromeDriver(options);
        DriverManager.driver.manage().window().maximize();

        DriverManager.driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        DriverManager.driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterSuite
    public void tearDown()
    {
        DriverManager.driver.quit();
    }
}

