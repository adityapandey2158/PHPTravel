package hooks;

import java.time.Duration;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.BrowserFactory;
import utils.ConfigReader;

public class Hooks extends BaseTest {

    @Before
    public void setUp() {

        driver = BrowserFactory.initDriver(
                ConfigReader.get("browser")
        );

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        driver.get(ConfigReader.get("url"));

        System.out.println("DRIVER INITIALIZED");
    }

    @After
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println(" DRIVER CLOSED");
        }
    }
}