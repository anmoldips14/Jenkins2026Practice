package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestContext {
    private WebDriver driver;

    public TestContext() {
        driver = new ChromeDriver(); // or any driver setup
    }

    public WebDriver getDriver() {
        return driver;
    }
}
