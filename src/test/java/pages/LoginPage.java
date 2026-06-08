package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

import javax.xml.xpath.XPath;


public class LoginPage extends CommonMethods {
    @FindBy(xpath = "//input[@name='username']")
    public WebElement usernameField;

    @FindBy(xpath = "//input[@name='password']")
    public WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement loginButton;

    @FindBy(css = ".oxd-input-field-error-message")
    public WebElement usernameError;

    @FindBy(xpath = "//span[text()='Required']")
    public WebElement passwordError;

    @FindBy(css = ".oxd-alert-content--error")
    public WebElement invalidCredential;

    @FindBy(xpath = "//span[text()='Dashboard']")
    public WebElement dashboardText;





    public LoginPage(){
        PageFactory.initElements(driver,this);
    }
}
