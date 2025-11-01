package com.company.framework.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.company.framework.drivers.DriverFactory.getDriver;

public class BasePage {
    protected WebDriver driver;

    public BasePage(){
        driver = getDriver();
    }

    public void click(By locator){
    driver.findElement(locator).click();
    }

    public void type(By locator, String text){
    driver.findElement(locator).sendKeys(text);
    }
    public String getText(By locator){
        return driver.findElement(locator).getText();
    }

}
