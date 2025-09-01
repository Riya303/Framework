package pages;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage extends BasePage {

    
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By labsLogo = By.xpath("//div[text()='Swag Labs']");
    private By products = By.xpath("//span[text()='Products']");

    

    public boolean checkLogoIsDisplayed() {
        return isElementDisplayed(labsLogo); 
    }
    
    public boolean checkProductIsDisplayed() {
        return isElementDisplayed(products); 
    }

    public void enterUsername(String username) {
        WebElement usernameInput = driver.findElement(usernameField);
        usernameInput.clear();
        usernameInput.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passwordInput = driver.findElement(passwordField);
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }
    public void clickLoginButton() {
        WebElement loginBtn = driver.findElement(loginButton);
        loginBtn.click();
    }

    
    
}
