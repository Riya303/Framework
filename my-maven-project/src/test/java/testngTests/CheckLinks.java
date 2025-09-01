package testngTests;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.DriverFactory;
import org.testng.annotations.Optional;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckLinks {

    private WebDriver driver;
    @BeforeTest
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) {
        // Code here runs before each @Test method
        driver = DriverFactory.initDriver(browser); // Initialize the driver
        driver.manage().window().maximize();
    }


    @Test
    public void clickOnLink() throws IOException{
        driver.get("file:///C:/Users/agarw/Downloads/links.html");
        List<WebElement> links = driver.findElements(By.tagName("a"));
        String parentWindow = driver.getWindowHandle();
        SoftAssert softAssert = new SoftAssert();
        
        for(int i=0;i<links.size();i++){
            String linkurl = links.get(i).getAttribute("href");
            URL url = new URL(linkurl);
            URLConnection connection = url.openConnection();
            HttpURLConnection httpConnection = (HttpURLConnection) connection;
            try{
                httpConnection.connect();
            }
            catch (IOException e) {
                System.out.println("WARNING: Unable to connect to " + linkurl);
                continue; // Skip to the next link if connection fails
            }
            if(httpConnection.getResponseCode() == 200) {
            
                String text= (links.get(i).getText());
                links.get(i).click();

                Set<String> windowHandles = driver.getWindowHandles();
                List<String> numberList = new ArrayList<>(windowHandles);
                        driver.switchTo().window(numberList.get(i+1));
                        System.out.println(driver.getCurrentUrl());
                        softAssert.assertTrue(driver.getCurrentUrl().toLowerCase().contains(text.toLowerCase()), "URL does not contain link text!");
                    
                    if (!driver.getCurrentUrl().toLowerCase().contains(text.toLowerCase())) {
                        System.out.println("WARNING: URL does not contain link text!");
                    }
                    driver.switchTo().window(parentWindow);
                
            }
            else {
                System.out.println("WARNING: Link is broken - " + linkurl);
            }
           
        }
         driver.quit();
            
    }
}

         

/*@BeforeSuite
  @BeforeTest
    @BeforeClass once before the first @Test method
      @BeforeMethod before each @Test method.
        @Test
      @AfterMethod
    @AfterClass
  @AfterTest
@AfterSuite*/