package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver)
    {
        super(driver);
    }
    @FindBy(xpath = "//input[@id='user-name']")
    WebElement txtUserName;
    @FindBy(xpath = "//input[@id='password']")
    WebElement txtPassword;
    @FindBy(xpath = "//input[@id='login-button']")
    WebElement btnLogin;

    public void setUserName(String user){
        txtUserName.sendKeys(user);
    }
    public void setPassword(String pass){
        txtPassword.sendKeys(pass);
    }
    public void clickLogin(){
        btnLogin.click();
    }
}
