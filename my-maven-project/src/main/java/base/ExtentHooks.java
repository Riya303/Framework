package base;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.ExtentTest;
import utils.ExtentManager;
import utils.ScreenShot;

public class ExtentHooks {

    @Before
    public void beforeScenario(Scenario scenario){
        
        ExtentTest test = ExtentManager.getInstance().createTest(scenario.getName());
        ExtentManager.setScenario(test);
        
    }

    @AfterStep
    public void afterStep(Scenario scenario){
        
        if (scenario.isFailed()) {
            //cucmber
            byte[] screenshot = ScreenShot.captureScreenshotBytes(DriverFactory.getDriver());
            scenario.attach(screenshot, "image/png", "Screenshot");

            //extent
            ExtentManager.getScenario().log(Status.FAIL, "Step Failed");
            ScreenShot.attachScreenshotToExtent(ExtentManager.getScenario(), DriverFactory.getDriver());
        } 
        else {
            ExtentManager.getScenario().log(Status.PASS, "Step Passed");
        }
    }

    

    @After
    public void afterScenario(){
        DriverFactory.closeDriver();
       ExtentManager.flush();
    }

}
