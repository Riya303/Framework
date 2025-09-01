package runners;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


    @CucumberOptions(
        features = "src\\test\\java\\resources\\features",
        glue = {"stepdefs","base"},
        plugin = {"pretty", "html:target/cucumber-reports.html", "json:target/cucumber.json"},
        monochrome = true
        //tags = "@Login" // Specify the tag for the scenario you want to run
    )

    @Listeners({utils.ListenersUtil.class})
    public class TestRunner extends AbstractTestNGCucumberTests {

   
}
