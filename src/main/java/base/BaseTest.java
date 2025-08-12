package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import utils.WebDriverFactory;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        ConfigReader.initProp();
        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("url");

        driver = WebDriverFactory.initDriver(browser);
        driver.get(url);
    }

    @AfterMethod
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
}
