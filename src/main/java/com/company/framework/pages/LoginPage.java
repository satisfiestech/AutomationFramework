package com.company.framework.pages;

import com.company.framework.base.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private By userNameField = By.xpath("");
    private By PasswordField = By.xpath("");
    private By LoginButton = By.xpath("");
    private By RegisterButton = By.xpath("");

    public HomePage login(String username, String password){
        type(userNameField,username);
        type(PasswordField, password);
        return new HomePage();
    }

}
