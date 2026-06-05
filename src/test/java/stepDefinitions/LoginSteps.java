package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pageObjects.LoginPage;

import java.io.IOException;

public class LoginSteps {
    WebDriver driver;
    LoginPage lp;

    @Given("user is navigating to login page")
    public void user_is_navigating_to_login_page() {
       lp = new LoginPage(BaseClass.getDriver());

    }

    @When("user enters username and password")
    public void userEntersUsernameAndPassword() throws IOException {
        String username = BaseClass.getProperties().getProperty("username");
        String password = BaseClass.getProperties().getProperty("password");

        lp.setUserName(username);
        lp.setPassword(password);
    }

    @And("click on login button")
    public void click_on_login_button() {
    lp.clickLogin();
    }





}
