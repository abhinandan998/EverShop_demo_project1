package pageObject;

import java.util.*;
import Component.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends AbstractComponent {

    //page Factory
    @FindBy(xpath = "//input[@name='email']")
    WebElement emailField;

    @FindBy(xpath = "//input[@name='password']")
    WebElement passwordFiled;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement signInButton;

    public LoginPage(WebDriver driver)
    {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void openLoginPage(String url)
    {
        driver.get(url);
        waitForURlContains("account");
    }
    public void login(String email, String password)
    {
        sendkeys(emailField, email);
        sendkeys(passwordFiled, password);


        Click(signInButton);

    }

}
