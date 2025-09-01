package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class BasePage {
    protected WebDriver driver;
    protected Actions actions;
    protected Alert alerts;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        
    }


    // Basic Actions
    public void click(By by) {
        driver.findElement(by).click();
    }

    public void type(By by, String text) {
        driver.findElement(by).clear();
        driver.findElement(by).sendKeys(text);
    }

    public String getText(By by) {
        return driver.findElement(by).getText();
    }

    public boolean isElementDisplayed(By by) {
        try {
            return driver.findElement(by).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    // Dropdowns
    public void selectByVisibleText(By by, String text) {
        Select select = new Select(driver.findElement(by));
        select.selectByVisibleText(text);
    }

    public void selectByValue(By by, String value) {
        Select select = new Select(driver.findElement(by));
        select.selectByValue(value);
    }

    public void selectByIndex(By by, int index) {
        Select select = new Select(driver.findElement(by));
        select.selectByIndex(index);
    }

    // Actions
    public void hoverOverElement(By by) {
        actions.moveToElement(driver.findElement(by)).perform();
    }

    public void doubleClick(By by) {
        actions.doubleClick(driver.findElement(by)).perform();
    }

    public void rightClick(By by) {
        actions.contextClick(driver.findElement(by)).perform();
    }

    public void dragAndDrop(WebElement source, WebElement target) {
        actions.dragAndDrop(source, target).perform();
    }

   

    // Frames and Alerts
    public void switchToFrameByIndex(int index) {
        driver.switchTo().frame(index);
    }

    public void switchToFrameByElement(By by) {
        driver.switchTo().frame(driver.findElement(by));
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    public void acceptAlert() {
        
       driver.switchTo().alert().accept();
       
    }

    public void dismissAlert() {
         driver.switchTo().alert().dismiss();
    }

    public String getAlertText() {
        return driver.switchTo().alert().getText();
    }

    // Browser Info
    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
