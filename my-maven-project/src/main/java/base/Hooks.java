package base;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    public WebDriver driver;
    

    @Before
    public void setUp() {
        driver = DriverFactory.initDriver(ConfigReader.get("browser"));
        driver.get(ConfigReader.get("url")); // 👈 Launch URL here
       
    }

    @After
    public void tearDown(){
        DriverFactory.closeDriver();
    }
}

