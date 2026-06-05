package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;




public class BaseClass {
    static WebDriver driver;
    static Properties p;

    public static WebDriver initializeBrowser() throws IOException {
        if (getProperties().getProperty("browser").equalsIgnoreCase("chrome")) {
            driver=new ChromeDriver();

        }
        else {
            System.out.println("Browser not loaded");
        }
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        return driver;

    }


    public static WebDriver getDriver() {
        return driver;
    }

    public static Properties getProperties() throws IOException {
        FileReader file = new FileReader(System.getProperty("user.dir") + "/src/test/resources/config.properties");
        p = new Properties();
        p.load(file);
        return p;
    }
    public static void closeDriver() {
        if(driver != null) {
            driver.quit();
            driver = null;
        }
    }

}
