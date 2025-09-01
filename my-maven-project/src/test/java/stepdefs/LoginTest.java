package stepdefs;
import io.cucumber.java.en.*;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import base.DriverFactory;

import pages.LoginPage;
import utils.ConfigReader; 

public class LoginTest {
  
    WebDriver driver;
    LoginPage loginPage;
    SoftAssert softAssert = new SoftAssert();

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
          driver = DriverFactory.getDriver();  
         loginPage = new LoginPage(driver);
        softAssert.assertTrue(loginPage.checkLogoIsDisplayed());
    }

    @When("the user enters valid username and password")
    public void the_user_enters_valid_username_and_password() {
        loginPage.enterUsername(ConfigReader.get("username"));
        loginPage.enterPassword(ConfigReader.get("password"));
        loginPage.clickLoginButton();

    }

    @Then("the user should be redirected to the dashboard page")
    public void the_user_should_be_redirected_to_the_dashboard_page() throws InterruptedException {
        
        Assert.assertTrue(loginPage.checkProductIsDisplayed());
    }

}
