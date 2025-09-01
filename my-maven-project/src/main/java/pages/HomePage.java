package pages;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    HomePage(WebDriver driver){
        super(driver);
    }

    private By productsLogo = By.id("");
}
