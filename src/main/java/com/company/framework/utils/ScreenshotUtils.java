package com.company.framework.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotUtils {

    public static void capture(WebDriver driver,String screenshotName){

        File file = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

    }

}
