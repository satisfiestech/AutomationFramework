package com.company.framework.drivers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver(String browser){
        if (driver.get() == null) {

            if (browser.equalsIgnoreCase("chrome")) {
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver());
            }
            if (browser.equalsIgnoreCase("edge")) {
                WebDriverManager.chromedriver().setup();
                driver.set(new EdgeDriver());
            }
            if (browser.equalsIgnoreCase("firefox")) {
                WebDriverManager.chromedriver().setup();
                driver.set(new FirefoxDriver());
            } else {
                throw new IllegalArgumentException("Unsupported browser: " + browser);
            }
            getDriver().manage().window().maximize();
        }
    }
    public static WebDriver getDriver(){
        return driver.get();
    }

    public static void quitDriver(){
        if(getDriver()!=null) {
            getDriver().quit();
            driver.remove();
        }
    }

}
