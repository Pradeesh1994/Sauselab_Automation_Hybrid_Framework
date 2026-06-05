package hooks;

import factory.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.util.Properties;

public class Hooks {
    WebDriver driver;
    Properties p;

    @Before
    public void setup() throws IOException {
        System.out.println("Before Hook Executed");
    driver= BaseClass.initializeBrowser();
    p =BaseClass.getProperties();
    driver.get(p.getProperty("appURL"));

    }

    @After
    public void tearDown() {
        System.out.println("After Hook Executed");

        BaseClass.closeDriver();
    }
}
