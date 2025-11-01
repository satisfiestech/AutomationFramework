package com.company.tests.ui;

import com.company.framework.base.BaseTest;
import com.company.framework.pages.HomePage;
import com.company.framework.pages.LoginPage;
import com.company.framework.utils.LoggerUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginUiTest extends BaseTest {

    @Test
    public void loginTest() {
        LoginPage loginpage = new LoginPage();
        HomePage homepage = loginpage.login("user", "pass");
        Assert.assertTrue(homepage.isDisplayed());
        LoggerUtils.info("login ui successfully validated");
    }
}
