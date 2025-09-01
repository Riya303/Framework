package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverFactory;

public class WaitsUtil {

    WebDriver driver;
    private WebDriverWait wait;

    WaitsUtil() {
        driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

     public void setImplicitWait(long seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    public WebElement waitForElementToBeVisible(By locator) {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    public boolean waitForTextToBePresent(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public void waitForPageToLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(
            webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }

     /** ===================== FLUENT WAIT ===================== **/
    public WebElement waitForElementWithFluentWait(By locator, int timeoutSec, int pollingSec) {
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(timeoutSec))
            .pollingEvery(Duration.ofSeconds(pollingSec))
            .ignoring(NoSuchElementException.class)
            .ignoring(StaleElementReferenceException.class);

        return fluentWait.until(driver -> driver.findElement(locator));
    }
    
     /** ===================== CUSTOM WAIT ===================== **/
    public boolean waitUntilElementHasAttribute(By locator, String attr, String expectedValue, int timeoutSec) {
        long endTime = System.currentTimeMillis() + timeoutSec * 1000;
        while (System.currentTimeMillis() < endTime) {
            try {
                String value = driver.findElement(locator).getAttribute(attr);
                if (value != null && value.contains(expectedValue)) {
                    return true;
                }
            } catch (NoSuchElementException ignored) {}
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        }
        return false;
    }
}
